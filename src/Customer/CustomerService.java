package Customer;

import java.io.*;
import java.util.ArrayList;

public class CustomerService {
    
    public Customer findById(String customerId) {
    try {
        BufferedReader br = new BufferedReader(new FileReader("database.txt"));
        String line;
        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",");
            if (parts.length >= 3 && parts[0].trim().equals(customerId) 
                    && parts[2].trim().equals("Customer")) {
                br.close();
                return new Customer(parts[0].trim(), parts[0].trim(), "", "", "", parts[1].trim());
            }
        }
        br.close();
    } catch (Exception e) {
        e.printStackTrace();
    }
    return null;
    }

    public boolean updateCustomer(Customer updated) {
        
        // Update [CustomersDetails]
        ArrayList<String> customerLines = FileHelper.readSection("CustomersDetails");
        ArrayList<String> newCustomerLines = new ArrayList<String>();
        boolean found = false;
        for (String line : customerLines) {
            String[] parts = line.split(",");
            if (parts.length >= 1 && parts[0].trim().equals(updated.getCustomerId())) {
                newCustomerLines.add(updated.getCustomerId() + ","
                                   + updated.getName() + ","
                                   + updated.getEmail() + ","
                                   + updated.getPhone() + ","
                                   + updated.getAddress() + ","
                                   + updated.getPassword() + ","
                                   + "Customer");
                found = true;
            } else {
                newCustomerLines.add(line);
            }
        }
        if (found) {
            FileHelper.updateSection("CustomersDetails", newCustomerLines);
        }
        
        // Update [Users]
        ArrayList<String> userLines = FileHelper.readSection("Users");
        ArrayList<String> newUserLines = new ArrayList<String>();
        for (String line : userLines) {
            String[] parts = line.split(",");
            if (parts.length >= 4
                    && parts[0].trim().equals(updated.getCustomerId())
                    && parts[2].trim().equals("Customer")) {
                newUserLines.add(parts[0].trim() + ","
                               + updated.getPassword() + ","
                               + parts[2].trim() + ","
                               + updated.getName());
            } else {
                newUserLines.add(line);
            }
        }
        FileHelper.updateSection("Users", newUserLines);
        
        // Update [Customers]
        ArrayList<String> basicLines = FileHelper.readSection("Customers");
        ArrayList<String> newBasicLines = new ArrayList<String>();
        for (String line : basicLines) {
            String[] parts = line.split(",");
            if (parts.length >= 1 && parts[0].trim().equals(updated.getCustomerId())) {
                String plateNumber = parts.length >= 4 ? parts[3].trim() : ""; // plate number 保持不变
                newBasicLines.add(updated.getCustomerId() + ","
                                + updated.getName() + ","
                                + updated.getPhone() + ","
                                + plateNumber + ","
                                + updated.getPassword());
            } else {
                newBasicLines.add(line);
            }
        }
        FileHelper.updateSection("Customers", newBasicLines);

        return found;
    }

    public ArrayList<String[]> getServiceHistory(String customerId) {
        ArrayList<String[]> result = new ArrayList<String[]>();
        ArrayList<String> lines = FileHelper.readSection("Appointments");
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length >= 7 && parts[1].trim().equals(customerId)) {
                result.add(parts);
            }
        }
        return result;
    }

    public ArrayList<String[]> getPaymentHistory(String customerId) {
        ArrayList<String[]> result = new ArrayList<String[]>();
        ArrayList<String> lines = FileHelper.readSection("Payments");
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length >= 7 && parts[2].trim().equals(customerId)) {
                result.add(parts);
            }
        }
        return result;
    }

    public ArrayList<String[]> getFeedbacks(String customerId) {
        ArrayList<String[]> result = new ArrayList<String[]>();
        ArrayList<String> lines = FileHelper.readSection("Feedbacks");
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length >= 6 && parts[2].trim().equals(customerId)) {
                result.add(parts);
            }
        }
        return result;
    }

    public void saveComment(String appointmentId, String customerId,
                            String targetRole, String targetId, String commentText, String date) {
        String line = appointmentId + "," + customerId + ","
                    + targetRole + "," + targetId + "," + commentText + "," + date;
        FileHelper.appendToSection("Details", line);
    }

    public ArrayList<String[]> getCommentsByCustomer(String customerId) {
        ArrayList<String[]> result = new ArrayList<String[]>();
        ArrayList<String> lines = FileHelper.readSection("Details");
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length >= 6 && parts[1].trim().equals(customerId)) {
                result.add(parts);
            }
        }
        return result;
    }

    public boolean commentExists(String appointmentId, String customerId, String targetRole) {
        ArrayList<String> lines = FileHelper.readSection("Details");
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length >= 3 && parts[0].trim().equals(appointmentId)
                    && parts[1].trim().equals(customerId) && parts[2].trim().equals(targetRole)) {
                return true;
            }
        }
        return false;
    }

    public String generateCommentId() {
        ArrayList<String> lines = FileHelper.readSection("Details");
        int max = 0;
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length >= 1) {
                try {
                    int num = Integer.parseInt(parts[0].trim().replace("CMT", ""));
                    if (num > max) max = num;
                } catch (NumberFormatException e) {
                }
            }
        }
        return String.format("CMT%03d", max + 1);
    }

    public void saveFeedback(String appointmentId, String customerId,
                             String feedbackText, String date) {
        String line = appointmentId + "," + customerId + ","
        + feedbackText + "," 
        + date;        
        FileHelper.appendToSection("Feedbacks", line);
    }

    public ArrayList<String[]> getFeedbacksByCustomer(String customerId) {
        ArrayList<String[]> result = new ArrayList<String[]>();
        ArrayList<String> lines = FileHelper.readSection("Feedbacks");
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length >= 3 && parts[1].trim().equals(customerId)) {
                result.add(parts);
            }
        }
        return result;
    }

    public boolean feedbackExists(String appointmentId, String customerId) {
        ArrayList<String> lines = FileHelper.readSection("Feedbacks");
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length >= 2 && parts[0].trim().equals(appointmentId)
                    && parts[1].trim().equals(customerId)) {
                return true;
            }
        }
        return false;
    }

    public String generateFeedbackId() {
        ArrayList<String> lines = FileHelper.readSection("Feedbacks");
        int max = 0;
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length >= 1) {
                try {
                    int num = Integer.parseInt(parts[0].trim().replace("F", ""));
                    if (num > max) max = num;
                } catch (NumberFormatException e) {
                }
            }
        }
        return String.format("F%03d", max + 1);
    }
}

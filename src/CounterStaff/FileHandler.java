package CounterStaff;


import java.util.ArrayList;
import javax.swing.*;
import java.io.*;

public class FileHandler {
    
    private static final String path = "database.txt";

    public static ArrayList<String> readSection(String sectionName) {
        ArrayList<String> lines = new ArrayList<>();
        try {

            BufferedReader br = new BufferedReader(new FileReader(path));
            String line;
            boolean inSection = false;

            while ((line = br.readLine()) != null) {
                line = line.trim();
                // start section
                if (line.equals("[" + sectionName + "]")) {
                    inSection = true;
                    continue;
                }
                // next section
                if (inSection && line.startsWith("[")) {
                    break;
                }
                // add data
                if (inSection && !line.isEmpty()) {
                    lines.add(line);
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error reading section.");
        }
        return lines;
    }
    public static void addToSection(String sectionName, String data) {

        try {

            ArrayList<String> lines = new ArrayList<>();
            BufferedReader br = new BufferedReader(new FileReader(path));

            String line;
            boolean inSection = false;
            boolean inserted = false;

            while ((line = br.readLine()) != null) {

                if (line.trim().equals("[" + sectionName + "]")) {

                    lines.add(line);
                    inSection = true;
                    continue;
                }

                if (inSection && line.startsWith("[") && !line.equals("[" + sectionName + "]")) {

                    if (!inserted) {
                        lines.add(data);
                        inserted = true;
                    }

                    lines.add(line);

                    inSection = false;
                    continue;
                }

                lines.add(line);
            }

            br.close();

            if (inSection && !inserted) {
                lines.add(data);
            }

            BufferedWriter bw = new BufferedWriter(new FileWriter(path));

            for (String l : lines) {
                bw.write(l);
                bw.newLine();
            }

            bw.close();


        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void overwriteSection(String sectionName, ArrayList<String> newData) {

        try {
            ArrayList<String> lines = new ArrayList<>();
            BufferedReader br = new BufferedReader(new FileReader(path));

            String line;
            boolean inSection = false;

            while ((line = br.readLine()) != null) {
                if (line.trim().equals("[" + sectionName + "]")) {

                    lines.add(line);
                    inSection = true;

                    // skip old section data
                    continue;
                }

                if (inSection && line.startsWith("[")) {

                    // insert new data before leaving section
                    for (String d : newData) {
                        lines.add(d);
                    }

                    lines.add(line);
                    inSection = false;
                    continue;
                }

                if (!inSection) {
                    lines.add(line);
                }
            }

            br.close();

            BufferedWriter bw = new BufferedWriter(new FileWriter(path));

            for (String l : lines) {
                bw.write(l);
                bw.newLine();
            }

            bw.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    //helper method
    private static ArrayList<String> toStringList(ArrayList<Customer> list) {

        ArrayList<String> result = new ArrayList<>();

        for (Customer c : list) {
            result.add(c.toString());
        }

        return result;
    }
    
    private static ArrayList<String> appointmentToStringList(ArrayList<Appointment> list) {

        ArrayList<String> result = new ArrayList<>();

        for (Appointment a : list) {

            result.add(a.toString());
        }

        return result;
    }
    
    public static void saveCustomer(Customer customer) {

        String customerLine =
                customer.toString();

        String userLine =
                customer.getCustomerID() + "," +
                customer.getPassword() + "," +
                "Customer," +
                customer.getName();

        addToSection("Customers", customerLine);
        addToSection("Users", userLine);
    }
    
    public static ArrayList<Customer> readCustomer() {

        ArrayList<Customer> customerList = new ArrayList<>();

        ArrayList<String> lines = readSection("Customers");

        for (String line : lines) {

            String[] data = line.split(",");

            Customer customer = new Customer(
                    data[0],
                    data[1],
                    data[2],
                    data[3],
                    data[4]
            );

            customerList.add(customer);
        }

        return customerList;
    }
    
    public static void overwriteCustomerFile(ArrayList<Customer> customerList) {

        try {

            FileWriter fw = new FileWriter(path);
            BufferedWriter bw = new BufferedWriter(fw);

            for (Customer c : customerList) {

                bw.write(c.toString());
                bw.newLine();
            }

            bw.close();

            System.out.println("Customer file updated.");

        } catch (IOException e) {

            System.out.println("Error updating file.");
        }
    }
    
    public static void updateCustomer(
            String customerID,
            String newName,
            String newPhone,
            String newCarPlate,
            String newPassword) {

        ArrayList<Customer> list = readCustomer();

        for (Customer c : list) {

            if (c.getCustomerID().equals(customerID)) {
                c.setName(newName);
                c.setPhone(newPhone);
                c.setCarPlate(newCarPlate);
                c.setPassword(newPassword);
            }
        }

        overwriteSection("Customers", toStringList(list));
        
        ArrayList<String> users = readSection("Users");

        ArrayList<String> updatedUsers = new ArrayList<>();

        for (String line : users) {

            String[] data = line.split(",");

            if (data[0].equals(customerID)) {

                line =
                        customerID + "," +
                        newPassword + "," +
                        data[2] + "," +
                        newName;
            }

            updatedUsers.add(line);
        }

        overwriteSection("Users", updatedUsers);
    }
    
    
    
    public static void deleteCustomer(String customerID) {

        // ===== DELETE FROM CUSTOMERS =====

        ArrayList<Customer> customerList = readCustomer();

        ArrayList<Customer> updatedCustomers = new ArrayList<>();

        for (Customer c : customerList) {

            if (!c.getCustomerID().equals(customerID)) {

                updatedCustomers.add(c);
            }
        }

        overwriteSection("Customers", toStringList(updatedCustomers));



        // ===== DELETE FROM USERS =====

        ArrayList<String> users = readSection("Users");

        ArrayList<String> updatedUsers = new ArrayList<>();

        for (String line : users) {

            String[] data = line.split(",");

            // data[0] = userID
            if (!data[0].equals(customerID)) {

                updatedUsers.add(line);
            }
        }

        overwriteSection("Users", updatedUsers);

        System.out.println("Customer deleted successfully.");
    }
    
    public static void saveAppointment(Appointment a) {

        if (a == null) return;

        addToSection("Appointments", a.toString());
    }
    
    public static ArrayList<Appointment> readAppointment() {

        ArrayList<Appointment> list = new ArrayList<>();

        ArrayList<String> lines = readSection("Appointments");

        for (String line : lines) {

            String[] data = line.split(",");

            Appointment a = new Appointment(
                    data[0],
                    data[1],
                    data[2],
                    data[3],
                    data[4],
                    data[5],
                    data[6]
            );

            list.add(a);
        }

        return list;
    }
    
    public static boolean isTechnicianAvailable(String techID, String date, String time) {

        ArrayList<Appointment> list = readAppointment();

        for (Appointment a : list) {

            if (a.getTechnicianID() != null
                && a.getTechnicianID().equals(techID)
                && a.getDate().equals(date)
                && a.getTime().equals(time)) {

                return false;
            }
        }

        return true;
    }
    
    public static void assignTechnician(String appointmentID, String techID) {

        ArrayList<Appointment> list = readAppointment();
        for (Appointment a : list) {
            if (a.getAppointmentID().equals(appointmentID)) {
                boolean available =
                        isTechnicianAvailable(
                                techID,
                                a.getDate(),
                                a.getTime()
                        );

                if (available) {

                    a.setTechnicianID(techID);
                    a.setStatus("Assigned");

                    overwriteSection("Appointments", appointmentToStringList(list));

                    JOptionPane.showMessageDialog(null, "Assigned successfully.");
                } else {

                    JOptionPane.showMessageDialog(null, "Technician not available.");
                }
                return;
            }
        }
    }
    
    public static void overwriteAppointmentFile(ArrayList<Appointment> list) {

        try {

            FileWriter fw = new FileWriter(path, true);
            BufferedWriter bw = new BufferedWriter(fw);

            for (Appointment a : list) {

                bw.write(a.toString());
                bw.newLine();
            }

            System.out.println("Appointment file updated.");
            bw.close();

        } catch (IOException e) {

            System.out.println("Error updating appointment file.");
        }
    }
    
    public static void deleteAppointment(String appointmentID) {

        ArrayList<Appointment> list = readAppointment();

        ArrayList<Appointment> updatedList = new ArrayList<>();

        for (Appointment a : list) {

            if (!a.getAppointmentID().equals(appointmentID)) {

                updatedList.add(a);
            }
        }

        overwriteSection("Appointments",
                appointmentToStringList(updatedList));

        //System.out.println("Appointment deleted successfully.");
    }
    

    
    public static void markAppointmentCompleted(String appointmentID) {

        ArrayList<Appointment> list = readAppointment();

        for (Appointment a : list) {

            if (a.getAppointmentID().equals(appointmentID)) {

                a.setStatus("Completed");
            }
        }

        overwriteSection("Appointments",
                appointmentToStringList(list));

        //System.out.println("Appointment marked as completed.");
    }

    public static void savePayment(Payment p) {
        if (p == null) {
            System.out.println("DEBUG: p is null!");
            return;
        }
        addToSection("CounterStaffPayments", p.toString());
    }
    
    public static ArrayList<Payment> readPayment() {

        ArrayList<Payment> paymentList = new ArrayList<>();

        ArrayList<String> lines = readSection("CounterStaffPayments");

        for (String line : lines) {

            String[] data = line.split(",");

            if (data.length < 5) {
                continue;
            }

            Payment p = new Payment(
                    data[0],
                    data[1],
                    Double.parseDouble(data[2]),
                    data[3],
                    data[4],
                    data.length > 5 ? data[5] : ""
            );

            paymentList.add(p);
        }

        return paymentList;
    }
    
    public static String getCustomerIdFromAppointment(String appointmentId) {
        ArrayList<String> lines = readSection("Appointments");
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length >= 2 && parts[0].trim().equals(appointmentId)) {
                return parts[1].trim(); // Customer ID
            }
        }
        return "";
    }
    
    private static String generateReceiptId() {
        ArrayList<String> lines = readSection("Payments");
        int max = 0;
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length >= 1) {
                try {
                    int num = Integer.parseInt(parts[0].trim().replace("R", ""));
                    if (num > max) max = num;
                } catch (NumberFormatException e) {}
            }
        }
        return String.format("R%03d", max + 1);
    }
    
    public static void savePaymentForCustomer(Payment p, String customerId) {
        String receiptId = generateReceiptId();
        String date = java.time.LocalDate.now().toString();

        ArrayList<String> apptLines = readSection("Appointments");
        String serviceType = "Normal Service";
        for (String line : apptLines) {
            String[] parts = line.split(",");
            if (parts.length >= 4 && parts[0].trim().equals(p.getAppointmentID())) {
                serviceType = parts[3].trim() + " Service";
                break;
            }
        }
        String line = receiptId + ","
                    + p.getAppointmentID() + ","
                    + customerId + ","
                    + date + ","
                    + serviceType + ","
                    + p.getAmount() + ","
                    + p.getMethod();

        addToSection("Payments", line);
    }
}
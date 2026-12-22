package CounterStaff;

import java.io.*;

public class Payment {

    private String paymentID;
    private String appointmentID;
    private double amount;
    private String paymentMethod;
    private String status;
    private String serviceType;
    private String customerID;

    public Payment(String paymentID,
                   String appointmentID,
                   double amount,
                   String paymentMethod,
                   String status,
                   String serviceType) {

        this.paymentID = paymentID;
        this.appointmentID = appointmentID;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.status = status;
        this.serviceType = serviceType;
        this.customerID = customerID;
    }

    public String getAppointmentID() {
        return appointmentID;
    }

    public double getAmount() {
        return amount;
    }
    
    public String getPaymentID() {
        return paymentID;
    }

    public String getMethod() {
        return paymentMethod;
    }

    public String getStatus() {
        return status;
    }
    
    public String getServiceType() { 
        return serviceType; 
    }
    
    public String getCustomerID() { 
        return customerID; 
    }

    @Override
    public String toString() {
        return paymentID + "," +
               appointmentID + "," +
               amount + "," +
               paymentMethod + "," +
               status + "," +
               serviceType;
    }
    
    public static double getServicePrice(String serviceType) {

        if (serviceType.equals("Normal")) {
            return 100.0;
        } else {
            return 300.0;
        }
    }
    
    public static String generateReceipt(Payment p) {

        return "========== RECEIPT ==========\n" +
               "Payment ID: " + p.getPaymentID() + "\n" +
               "Appointment ID: " + p.getAppointmentID() + "\n" +
               "Amount Paid: RM " + p.getAmount() + "\n" +
               "Method: " + p.getMethod() + "\n" +
               "Status: " + p.getStatus() + "\n" +
               "=============================";
    }
}
package CounterStaff;

public class Appointment {

    private String appointmentID;
    private String customerID;
    private String technicianID;
    private String serviceType; // Normal / Major
    private String date;
    private String time;
    private String status; // Pending / Completed

    public Appointment(String appointmentID,
                       String customerID,
                       String technicianID,
                       String serviceType,
                       String date,
                       String time,
                       String status) {

        this.appointmentID = appointmentID;
        this.customerID = customerID;
        this.technicianID = technicianID;
        this.serviceType = serviceType;
        this.date = date;
        this.time = time;
        this.status = status;
    }

    public String getAppointmentID() {
        return appointmentID;
    }

    public String getCustomerID() {
        return customerID;
    }

    public String getTechnicianID() {
        return technicianID;
    }

    public String getServiceType() {
        return serviceType;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getStatus() {
        return status;
    }

    public void setTechnicianID(String technicianID) {
        this.technicianID = technicianID;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return appointmentID + "," +
               customerID + "," +
               technicianID + "," +
               serviceType + "," +
               date + "," +
               time + "," +
               status;
    }
}
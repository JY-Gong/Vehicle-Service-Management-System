package CounterStaff;

public class Customer {
    
    private String customerID;
    private String name;
    private String phone;
    private String carPlate;
    private String password;

    // Constructor
    public Customer(String customerID, String name,
                    String phone, String carPlate,
                    String password) {

        this.customerID = customerID;
        this.name = name;
        this.phone = phone;
        this.carPlate = carPlate;
        this.password = password;
    }

    // Getter
    public String getCustomerID() {
        return customerID;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getCarPlate() {
        return carPlate;
    }

    public String getPassword() {
        return password;
    }

    // Setter
    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setCarPlate(String carPlate) {
        this.carPlate = carPlate;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // Convert to text file format
    @Override
    public String toString() {
        return customerID + "," + name + "," +
               phone + "," + carPlate + "," +
               password;
    }
}
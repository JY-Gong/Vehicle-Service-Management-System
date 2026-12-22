package Customer;

public class Customer {

    private String customerId;
    private String name;
    private String email;
    private String phone;
    private String address;
    private String password;

    public Customer(String customerId, String name, String email, String phone, String address, String password) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.password = password;
    }

    public String getCustomerId() { return customerId; }
    public String getName()       { return name; }
    public String getEmail()      { return email; }
    public String getPhone()      { return phone; }
    public String getAddress()    { return address; }
    public String getPassword()   { return password; }

    public void setName(String name)         { this.name = name; }
    public void setEmail(String email)       { this.email = email; }
    public void setPhone(String phone)       { this.phone = phone; }
    public void setAddress(String address)   { this.address = address; }
    public void setPassword(String password) { this.password = password; }

    public String toFileString() {
        return customerId + "," + name + "," + email + "," + phone + "," + address + "," + password + ",Customer";
    }

    public static Customer fromFileString(String line) {
        String[] parts = line.split(",");
        if (parts.length >= 7 && parts[6].trim().equals("Customer")) {
            return new Customer(parts[0].trim(), parts[1].trim(), parts[2].trim(),
                                parts[3].trim(), parts[4].trim(), parts[5].trim());
        }
        return null;
    }
}


package Customer;

public abstract class SystemUser {

    private String userId;
    private String password;
    private String role;

    public SystemUser(String userId, String password, String role) {
        this.userId = userId;
        this.password = password;
        this.role = role;
    }

    public String getUserId()   { return userId; }
    public String getPassword() { return password; }
    public String getRole()     { return role; }

    public void setPassword(String password) { this.password = password; }

    public abstract void showDashboard();
}

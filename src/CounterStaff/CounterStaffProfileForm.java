package CounterStaff;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.awt.Color;

public class CounterStaffProfileForm extends JFrame{
 
    private JTextField txtUserID, txtName;
    private JPasswordField txtPassword;
    private JTextField txtRole;
 
    private JButton btnUpdate;
 
    private String currentUserID;
 
    public CounterStaffProfileForm(String userID) {
 
        this.currentUserID = userID;
 
        setTitle("Counter Staff Profile");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
 
        getContentPane().setBackground(new Color(238, 238, 238));
        JLabel lblUserID = new JLabel("User ID:");
        JLabel lblPassword = new JLabel("Password:");
        JLabel lblRole = new JLabel("Role:");
        JLabel lblName = new JLabel("Name:");
 
        txtUserID = new JTextField();
        txtPassword = new JPasswordField();
        txtRole = new JTextField();
        txtName = new JTextField();
 
        btnUpdate = new JButton("Update Profile");
 
        lblUserID.setBounds(30, 30, 100, 25);
        txtUserID.setBounds(140, 30, 200, 25);
 
        lblPassword.setBounds(30, 70, 100, 25);
        txtPassword.setBounds(140, 70, 200, 25);
 
        lblRole.setBounds(30, 110, 100, 25);
        txtRole.setBounds(140, 110, 200, 25);
 
        lblName.setBounds(30, 150, 100, 25);
        txtName.setBounds(140, 150, 200, 25);
 
        btnUpdate.setBounds(120, 200, 150, 30);
 
        add(lblUserID);
        add(txtUserID);
        add(lblPassword);
        add(txtPassword);
        add(lblRole);
        add(txtRole);
        add(lblName);
        add(txtName);
        add(btnUpdate);
 
        loadProfile();
 
        btnUpdate.addActionListener(e -> updateProfile());
 
        setVisible(true);
    }
 
    private void loadProfile() {
 
        ArrayList<String> users = FileHandler.readSection("Users");
 
        for (String line : users) {
 
            String[] data = line.split(",");
 
            if (data[0].equals(currentUserID)) {
 
                txtUserID.setText(data[0]);
                txtPassword.setText(data[1]);
                txtRole.setText(data[2]);
                txtName.setText(data[3]);
 
                txtUserID.setEditable(false); // cannot edit
                txtRole.setEditable(false);   // cannot edit
 
                break;
            }
        }
    }
 
    private void updateProfile() {
 
        ArrayList<String> users = FileHandler.readSection("Users");
        ArrayList<String> updated = new ArrayList<>();
 
        for (String line : users) {
 
            String[] data = line.split(",");
 
            if (data[0].equals(currentUserID)) {
 
                String newPassword = new String(txtPassword.getPassword());
                String newName = txtName.getText();
 
                line = data[0] + "," +
                       newPassword + "," +
                       data[2] + "," +
                       newName;
            }
 
            updated.add(line);
        }
 
        FileHandler.overwriteSection("Users", updated);
 
        JOptionPane.showMessageDialog(this, "Profile updated successfully!");
    }
}


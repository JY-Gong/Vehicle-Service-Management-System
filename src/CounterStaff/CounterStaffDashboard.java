package CounterStaff;

import javax.swing.*;
import java.awt.Color;

 
public class CounterStaffDashboard extends JFrame {
 
    private String currentUserID;
    JButton btnEdit;
    JButton btnCustomer;
    JButton btnAppointment;
    JButton btnPayment;
 
    public CounterStaffDashboard(String userID) {
 
        this.currentUserID = userID;
        setTitle("Counter Staff Dashboard");
        setSize(500, 425);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        //setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
 
        setLayout(null);
 
        getContentPane().setBackground(new Color(238, 238, 238));
        JLabel counterStaff = new JLabel("Counter Staff - APU Automative");
        counterStaff.setBounds(130,20,200,50);
        btnEdit = new JButton("Edit Profile");
        btnCustomer = new JButton("Customer Management");
        btnAppointment = new JButton("Appointment Management");
        btnPayment = new JButton("Payment Management");
 
        btnEdit.setBounds(130, 70, 220, 40);
        btnCustomer.setBounds(130, 140, 220, 40);
        btnAppointment.setBounds(130, 210, 220, 40);
        btnPayment.setBounds(130, 280, 220, 40);
 
        add(counterStaff);
        add(btnEdit);
        add(btnCustomer);
        add(btnAppointment);
        add(btnPayment);
 
        // Button Events
 
        btnEdit.addActionListener(e -> {
            new CounterStaffProfileForm(currentUserID);
        });
        btnCustomer.addActionListener(e -> {
 
            new CustomerForm();
        });
 
        btnAppointment.addActionListener(e -> {
 
            new AppointmentForm();
        });
 
        btnPayment.addActionListener(e -> {
 
            new PaymentForm();
        });
 
        setVisible(true);
    }
}
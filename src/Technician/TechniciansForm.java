/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Technician;

/**
 *
 * @author User
 */
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class TechniciansForm extends JFrame{
    private String id;
    
    
    public TechniciansForm(String LogInID){
        this.id = LogInID;
        
        setTitle("Technicians");
        setSize(550,500);
        setLayout(null);
        getContentPane().setBackground(Color.gray);
        
        JLabel title = new JLabel("Technician Dashboard");
        title.setBounds(50,50,200,30);
        
        JButton btnUpdateProfile = new JButton("Update Profile");
        btnUpdateProfile.setBounds(50,100,240,60);
        
        JButton btnCheckAppointment = new JButton("Check Appointment");
        btnCheckAppointment.setBounds(50,180,240,60);
        
        btnUpdateProfile.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                new UpdateProfileForm(TechniciansForm.this.id);
            }
            
        });
        
        btnCheckAppointment.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                new CheckAppointmentForm(TechniciansForm.this.id);
            }
            
        });
        
        add(title);
        add(btnUpdateProfile);
        add(btnCheckAppointment);
        setVisible(true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }
}

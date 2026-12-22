/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Technician;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class CheckAppointmentForm extends JFrame{
    DefaultTableModel model;
    JTable tblAppointment;
    JScrollPane scroll;
    private String id;

    public CheckAppointmentForm(String UserID){
        this.id = UserID;
        
        setTitle("Appointments");
        setSize(1000,550);
        setLayout(null);
        getContentPane().setBackground(Color.gray);
        
        JLabel title = new JLabel("Check Appointment");
        title.setBounds(100,20,200,50);
        
        JLabel lblID = new JLabel("Appointment ID");
        lblID.setBounds(50,80,120,30);
        
        JTextField txtID = new JTextField();
        txtID.setBounds(170, 80, 120, 30);
        
        JButton btnDetail = new JButton("Check Issues");
        btnDetail.setBounds(50,130,120,30);
        
        JButton btnComplete = new JButton("Complete");
        btnComplete.setBounds(180,130,120,30);
        
        model = new DefaultTableModel(); 
        model.addColumn("Appointment ID");
        model.addColumn("Service Type");
        model.addColumn("Date");
        model.addColumn("Time");
        tblAppointment = new JTable(model);
        scroll = new JScrollPane(tblAppointment);
        scroll.setBounds(30,250,900,220);
        
        btnDetail.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                String AppointmentID = txtID.getText();
                String filepath = "database.txt";
                try(BufferedReader br = new BufferedReader(new FileReader(filepath))){
                    String line;
                    boolean section = false;
                    while((line = br.readLine())!=null){
                        if(line.contains("[Details]")){
                            section = true;
                            continue;
                        }
                        if(section && (line.contains("["))){
                            section = false;
                        }
                        if(section && !line.trim().isEmpty()){
                            String[] data = line.split(",");
                            if(data.length>=6){
                                if(data[0].trim().equals(AppointmentID)){
                                    String detail = data[4];
                                    JOptionPane.showMessageDialog(CheckAppointmentForm.this,detail);
                                }
                            }
                        }
                    }
                }
                catch(IOException f){
                    JOptionPane.showMessageDialog(CheckAppointmentForm.this,f.getMessage());
                }
            }
        });
        
        btnComplete.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                String AppointmentID = txtID.getText();
                new WriteCommentForm(AppointmentID);
            }
        });
        
        add(title);
        add(lblID);
        add(txtID);
        add(btnDetail);
        add(btnComplete);
        add(scroll);
        LoadTblAppointment();
        setVisible(true);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }
    private void LoadTblAppointment(){
        model.setRowCount(0);
        String filepath = "database.txt";
        try(BufferedReader br = new BufferedReader(new FileReader(filepath))){
            String line;
            boolean section = false;
            while((line = br.readLine())!=null){
                if(line.contains("[Appointments]")){
                    section = true;
                    continue;
                }
                if(section && (line.contains("["))){
                    section = false;
                }
                if(section && !line.trim().isEmpty()){
                    String[] data = line.split(",");
                    if(data.length >=4){
                        if(data[2].trim().equals(this.id) && data[6].trim().equals("Assigned"))
                        model.addRow(new Object[]{
                            data[0].trim(),
                            data[3].trim(),
                            data[4].trim(),
                            data[5].trim()
                        });
                    }
                }
            }
        }
        catch(IOException e){
            JOptionPane.showMessageDialog(this,e.getMessage());
        }
    }
}

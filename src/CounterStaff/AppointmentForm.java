package CounterStaff;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.awt.Color;

public class AppointmentForm extends JFrame {

    JLabel lblAppointmentID, lblCustomerID, lblTechnicianID;
    JLabel lblServiceType, lblDate, lblTime, lblStatus;

    JTextField txtAppointmentID, txtCustomerID, txtTechnicianID;
    JTextField txtServiceType, txtDate, txtTime, txtStatus;

    JButton btnAdd, btnAssign, btnDelete, btnComplete;

    JTable tblAppointment;
    JScrollPane scrollPane;

    DefaultTableModel model;

    public AppointmentForm() {

        setTitle("Appointment Management");
        setSize(1000, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(null);

        // Labels

        getContentPane().setBackground(new Color(238, 238, 238));
        lblAppointmentID = new JLabel("Appointment ID");
        lblCustomerID = new JLabel("Customer ID");
        lblTechnicianID = new JLabel("Technician ID");
        lblServiceType = new JLabel("Service Type");
        lblDate = new JLabel("Date");
        lblTime = new JLabel("Time");
        lblStatus = new JLabel("Status");

        // Text Fields

        txtAppointmentID = new JTextField();
        txtCustomerID = new JTextField();
        txtTechnicianID = new JTextField();
        txtServiceType = new JTextField();
        txtDate = new JTextField();
        txtTime = new JTextField();
        txtStatus = new JTextField();

        // Buttons

        btnAdd = new JButton("Create Appointment");
        btnAssign = new JButton("Assign Technician");
        btnDelete = new JButton("Delete Appointment");
        btnComplete = new JButton("Mark Completed");

        // Table

        model = new DefaultTableModel();

        model.addColumn("Appointment ID");
        model.addColumn("Customer ID");
        model.addColumn("Technician ID");
        model.addColumn("Service Type");
        model.addColumn("Date");
        model.addColumn("Time");
        model.addColumn("Status");

        tblAppointment = new JTable(model);

        scrollPane = new JScrollPane(tblAppointment);

        // Set Bounds

        lblAppointmentID.setBounds(30, 30, 120, 25);
        txtAppointmentID.setBounds(160, 30, 150, 25);

        lblCustomerID.setBounds(30, 70, 120, 25);
        txtCustomerID.setBounds(160, 70, 150, 25);

        lblTechnicianID.setBounds(30, 110, 120, 25);
        txtTechnicianID.setBounds(160, 110, 150, 25);

        lblServiceType.setBounds(30, 150, 120, 25);
        txtServiceType.setBounds(160, 150, 150, 25);

        lblDate.setBounds(350, 30, 100, 25);
        txtDate.setBounds(450, 30, 150, 25);

        lblTime.setBounds(350, 70, 100, 25);
        txtTime.setBounds(450, 70, 150, 25);

        lblStatus.setBounds(350, 110, 100, 25);
        txtStatus.setBounds(450, 110, 150, 25);

        btnAdd.setBounds(700, 30, 180, 30);
        btnAssign.setBounds(700, 80, 180, 30);
        btnDelete.setBounds(700, 130, 180, 30);
        btnComplete.setBounds(700, 180, 180, 30);

        scrollPane.setBounds(30, 250, 900, 220);

        // Add Components

        add(lblAppointmentID);
        add(txtAppointmentID);

        add(lblCustomerID);
        add(txtCustomerID);

        add(lblTechnicianID);
        add(txtTechnicianID);

        add(lblServiceType);
        add(txtServiceType);

        add(lblDate);
        add(txtDate);

        add(lblTime);
        add(txtTime);

        add(lblStatus);
        add(txtStatus);

        add(btnAdd);
        add(btnAssign);
        add(btnDelete);
        add(btnComplete);

        add(scrollPane);

        loadAppointmentTable();
        
        tblAppointment.addMouseListener(new java.awt.event.MouseAdapter() {

            public void mouseClicked(java.awt.event.MouseEvent evt) {

                int i = tblAppointment.getSelectedRow();

                txtAppointmentID.setText(model.getValueAt(i, 0).toString());
                txtCustomerID.setText(model.getValueAt(i, 1).toString());
                txtTechnicianID.setText(model.getValueAt(i, 2).toString());
                txtServiceType.setText(model.getValueAt(i, 3).toString());
                txtDate.setText(model.getValueAt(i, 4).toString());
                txtTime.setText(model.getValueAt(i, 5).toString());
                txtStatus.setText(model.getValueAt(i, 6).toString());
            }
        });
        
        btnAdd.addActionListener(e -> {

            Appointment a = new Appointment(
                    txtAppointmentID.getText(),
                    txtCustomerID.getText(),
                    "Not Assigned",
                    txtServiceType.getText(),
                    txtDate.getText(),
                    txtTime.getText(),
                    "Pending"
            );

            FileHandler.saveAppointment(a);

            loadAppointmentTable();
            clearFields();
        });
        
        btnAssign.addActionListener(e -> {

            FileHandler.assignTechnician(
                    txtAppointmentID.getText(),
                    txtTechnicianID.getText()
            );

            loadAppointmentTable();
            clearFields();
        });

        btnDelete.addActionListener(e -> {

            FileHandler.deleteAppointment(
                    txtAppointmentID.getText()
            );

            loadAppointmentTable();
            clearFields();
        });
        
        
        btnComplete.addActionListener(e -> {

            FileHandler.markAppointmentCompleted(
                    txtAppointmentID.getText()
            );

            loadAppointmentTable();
            clearFields();
        });
        
        setVisible(true);
    }
    
    
    public void loadAppointmentTable() {

        model.setRowCount(0);

        ArrayList<Appointment> list = FileHandler.readAppointment();

        for (Appointment a : list) {

            Object[] row = {
                    a.getAppointmentID(),
                    a.getCustomerID(),
                    a.getTechnicianID(),
                    a.getServiceType(),
                    a.getDate(),
                    a.getTime(),
                    a.getStatus()
            };

            model.addRow(row);
        }
    }
    
    
    public void clearFields() {

        txtAppointmentID.setText("");
        txtCustomerID.setText("");
        txtTechnicianID.setText("");
        txtServiceType.setText("");
        txtDate.setText("");
        txtTime.setText("");
        txtStatus.setText("");
    }
}
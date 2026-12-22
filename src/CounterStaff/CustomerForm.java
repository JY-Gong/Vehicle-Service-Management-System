package CounterStaff;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.awt.Color;

public class CustomerForm extends JFrame {

    JLabel lblCustomerID, lblName, lblPhone, lblCarPlate, lblPassword;

    JTextField txtCustomerID, txtName, txtPhone, txtCarPlate, txtPassword;

    JButton btnAdd, btnUpdate, btnDelete;

    JTable tblCustomer;
    JScrollPane scrollPane;

    DefaultTableModel model;

    public CustomerForm() {

        setTitle("Customer Management");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(null);

        getContentPane().setBackground(new Color(238, 238, 238));
        // Labels
        lblCustomerID = new JLabel("Customer ID");
        lblName = new JLabel("Name");
        lblPhone = new JLabel("Phone");
        lblCarPlate = new JLabel("Car Plate");
        lblPassword = new JLabel("Password");

        // Text Fields
        txtCustomerID = new JTextField();
        txtName = new JTextField();
        txtPhone = new JTextField();
        txtCarPlate = new JTextField();
        txtPassword = new JTextField();

        // Buttons
        btnAdd = new JButton("Add");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");

        // Table
        model = new DefaultTableModel();

        model.addColumn("Customer ID");
        model.addColumn("Name");
        model.addColumn("Phone");
        model.addColumn("Car Plate");
        model.addColumn("Password");

        tblCustomer = new JTable(model);

        scrollPane = new JScrollPane(tblCustomer);

        // Set Bounds

        lblCustomerID.setBounds(30, 30, 100, 25);
        txtCustomerID.setBounds(140, 30, 150, 25);

        lblName.setBounds(30, 70, 100, 25);
        txtName.setBounds(140, 70, 150, 25);

        lblPhone.setBounds(30, 110, 100, 25);
        txtPhone.setBounds(140, 110, 150, 25);

        lblCarPlate.setBounds(30, 150, 100, 25);
        txtCarPlate.setBounds(140, 150, 150, 25);

        lblPassword.setBounds(30, 190, 100, 25);
        txtPassword.setBounds(140, 190, 150, 25);

        btnAdd.setBounds(350, 30, 100, 30);
        btnUpdate.setBounds(350, 80, 100, 30);
        btnDelete.setBounds(350, 130, 100, 30);

        scrollPane.setBounds(30, 250, 720, 180);

        // Add Components

        add(lblCustomerID);
        add(txtCustomerID);

        add(lblName);
        add(txtName);

        add(lblPhone);
        add(txtPhone);

        add(lblCarPlate);
        add(txtCarPlate);

        add(lblPassword);
        add(txtPassword);

        add(btnAdd);
        add(btnUpdate);
        add(btnDelete);

        add(scrollPane);

        // Load Table
        loadCustomerTable();
        
        
        
        
        tblCustomer.addMouseListener(new java.awt.event.MouseAdapter() {

            public void mouseClicked(java.awt.event.MouseEvent evt) {

                int selectedRow = tblCustomer.getSelectedRow();

                txtCustomerID.setText(
                        model.getValueAt(selectedRow, 0).toString()
                );

                txtName.setText(
                        model.getValueAt(selectedRow, 1).toString()
                );

                txtPhone.setText(
                        model.getValueAt(selectedRow, 2).toString()
                );

                txtCarPlate.setText(
                        model.getValueAt(selectedRow, 3).toString()
                );

                txtPassword.setText(
                        model.getValueAt(selectedRow, 4).toString()
                );
            }
        });
        
        


        // Button Events

        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                if (txtCustomerID.getText().trim().isEmpty() ||
                    txtName.getText().trim().isEmpty() ||
                    txtPhone.getText().trim().isEmpty() ||
                    txtCarPlate.getText().trim().isEmpty() ||
                    txtPassword.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Text field cannot be empty.");
                    return;
                }
                
                Customer customer = new Customer(
                        txtCustomerID.getText(),
                        txtName.getText(),
                        txtPhone.getText(),
                        txtCarPlate.getText(),
                        txtPassword.getText()
                );

                FileHandler.saveCustomer(customer);

                loadCustomerTable();
                clearFields();
            }
        });

        btnUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                FileHandler.updateCustomer(
                        txtCustomerID.getText(),
                        txtName.getText(),
                        txtPhone.getText(),
                        txtCarPlate.getText(),
                        txtPassword.getText()
                );

                loadCustomerTable();
                clearFields();
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                FileHandler.deleteCustomer(
                        txtCustomerID.getText()
                );

                loadCustomerTable();
                clearFields();
            }
        });

        setVisible(true);
    }

    public void loadCustomerTable() {

        model.setRowCount(0);

        ArrayList<Customer> customerList = FileHandler.readCustomer();

        for (Customer c : customerList) {

            Object[] row = {
                c.getCustomerID(),
                c.getName(),
                c.getPhone(),
                c.getCarPlate(),
                c.getPassword()
            };

            model.addRow(row);
        }
    }
    
    public void clearFields() {

        txtCustomerID.setText("");
        txtName.setText("");
        txtPhone.setText("");
        txtCarPlate.setText("");
        txtPassword.setText("");
    }
}
package CounterStaff;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.awt.Color;

public class PaymentForm extends JFrame {

    JLabel lblPaymentID, lblAppointmentID, lblAmount, lblMethod, lblStatus, lblServiceType, lblCustomerID;;

    JTextField txtPaymentID, txtAppointmentID, txtAmount, txtMethod, txtStatus, txtServiceType, txtCustomerID;

    JButton btnPay, btnGenerateReceipt;

    JTable tblPayment;
    DefaultTableModel model;

    public PaymentForm() {

        setTitle("Payment Management");
        setSize(880, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(null);

        getContentPane().setBackground(new Color(238, 238, 238));
        // Labels
        lblPaymentID = new JLabel("Payment ID");
        lblAppointmentID = new JLabel("Appointment ID");
        lblAmount = new JLabel("Amount");
        lblMethod = new JLabel("Method");
        lblStatus = new JLabel("Status");
        lblServiceType = new JLabel("Service Type");
        lblCustomerID = new JLabel("Customer ID");

        // TextFields
        txtPaymentID = new JTextField();
        txtAppointmentID = new JTextField();
        txtAmount = new JTextField();
        txtMethod = new JTextField();
        txtStatus = new JTextField();
        txtServiceType = new JTextField();
        txtCustomerID = new JTextField();

        // Buttons
        btnPay = new JButton("Collect Payment");
        btnGenerateReceipt = new JButton("Generate Receipt");

        // Table
        model = new DefaultTableModel();

        model.addColumn("Payment ID");
        model.addColumn("Appointment ID");
        model.addColumn("Amount");
        model.addColumn("Method");
        model.addColumn("Status");
        model.addColumn("Service Type");

        tblPayment = new JTable(model);
        tblPayment.setModel(model);

        JScrollPane sp = new JScrollPane(tblPayment);

        // Layout
        lblPaymentID.setBounds(30, 30, 120, 25);
        txtPaymentID.setBounds(150, 30, 150, 25);

        lblAppointmentID.setBounds(30, 70, 120, 25);
        txtAppointmentID.setBounds(150, 70, 150, 25);

        lblAmount.setBounds(30, 110, 120, 25);
        txtAmount.setBounds(150, 110, 150, 25);

        lblMethod.setBounds(30, 150, 120, 25);
        txtMethod.setBounds(150, 150, 150, 25);

        lblStatus.setBounds(30, 190, 120, 25);
        txtStatus.setBounds(150, 190, 150, 25);
        
        lblServiceType.setBounds(30, 230, 120, 25);
        txtServiceType.setBounds(150, 230, 150, 25);
        
        lblCustomerID.setBounds(30, 270, 120, 25);
        txtCustomerID.setBounds(150, 270, 150, 25);

        btnPay.setBounds(350, 30, 180, 30);
        btnGenerateReceipt.setBounds(350, 80, 180, 30);

        sp.setBounds(30, 300, 800, 180);

        // Add
        add(lblPaymentID);
        add(txtPaymentID);

        add(lblAppointmentID);
        add(txtAppointmentID);

        add(lblAmount);
        add(txtAmount);

        add(lblMethod);
        add(txtMethod);

        add(lblStatus);
        add(txtStatus);
        
        add(lblServiceType);
        add(txtServiceType);
        
        add(lblCustomerID);
        add(txtCustomerID);

        add(btnPay);
        add(btnGenerateReceipt);
        add(sp);
        
        loadPaymentTable();
        
        tblPayment.revalidate();
        tblPayment.repaint();
        
        tblPayment.addMouseListener(new java.awt.event.MouseAdapter() {

            public void mouseClicked(java.awt.event.MouseEvent evt) {

                int i = tblPayment.getSelectedRow();

                txtPaymentID.setText(model.getValueAt(i, 0).toString());
                txtAppointmentID.setText(model.getValueAt(i, 1).toString());
                txtAmount.setText(model.getValueAt(i, 2).toString());
                txtMethod.setText(model.getValueAt(i, 3).toString());
                txtStatus.setText(model.getValueAt(i, 4).toString());
                txtServiceType.setText(model.getValueAt(i, 5).toString());
            }
        });
        
        btnPay.addActionListener(e -> {
            if (txtPaymentID.getText().trim().isEmpty() ||
                txtAppointmentID.getText().trim().isEmpty() ||
                txtAmount.getText().trim().isEmpty() ||
                txtMethod.getText().trim().isEmpty() ||
                txtServiceType.getText().trim().isEmpty() ||
                txtCustomerID.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(null, "Text field cannot be empty！", "WARNING", JOptionPane.WARNING_MESSAGE);
                return;
            }
            double amount = Double.parseDouble(txtAmount.getText());

            Payment p = new Payment(
                txtPaymentID.getText().trim(),
                txtAppointmentID.getText().trim(),
                amount,
                txtMethod.getText().trim(),
                "PAID",
                txtServiceType.getText().trim()
            );

            FileHandler.savePayment(p);
            
            FileHandler.savePaymentForCustomer(p, txtCustomerID.getText().trim());

            loadPaymentTable();
            clearFields();
        });
        
        btnGenerateReceipt.addActionListener(e -> {

            ArrayList<Payment> list = FileHandler.readPayment();

            for (Payment p : list) {

                if (p.getPaymentID().equals(txtPaymentID.getText())) {

                    JOptionPane.showMessageDialog(
                            null,
                            Payment.generateReceipt(p)
                    );
                }
            }
        });

        

        setVisible(true);
    }
    
    public void loadPaymentTable() {

        model.setRowCount(0);

        ArrayList<Payment> list = FileHandler.readPayment();

        for (Payment p : list) {

            Object[] row = {
                    p.getPaymentID(),
                    p.getAppointmentID(),
                    p.getAmount(),
                    p.getMethod(),
                    p.getStatus(),
                    p.getServiceType(),
            };

            model.addRow(row);
        }
    }
    
    public void clearFields() {

        txtPaymentID.setText("");
        txtAppointmentID.setText("");
        txtAmount.setText("");
        txtMethod.setText("");
        txtStatus.setText("");
        txtServiceType.setText("");
        txtCustomerID.setText("");
    }
}
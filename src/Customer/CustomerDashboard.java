package Customer;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class CustomerDashboard extends JFrame implements ActionListener, Feedbackable {

    private Customer currentCustomer;
    private CustomerService service;

    private JTextField txtName;
    private JTextField txtEmail;
    private JTextField txtPhone;
    private JTextField txtAddress;
    private JPasswordField txtCurrentPwd;
    private JPasswordField txtNewPwd;
    private JPasswordField txtConfirmPwd;
    private JButton btnSaveProfile;

    private DefaultTableModel serviceModel;
    private JButton btnRefreshService;

    private DefaultTableModel paymentModel;
    private JButton btnRefreshPayment;

    private JComboBox<String> cmbFeedbackAppt;
    private JTextArea txtFeedback;
    private JButton btnSubmitFeedback;
    private DefaultTableModel feedbackModel;
    private JButton btnRefreshFeedback;

    private JComboBox<String> cmbAppointment;
    private JComboBox<String> cmbRole;
    private JTextField txtTargetId;
    private JTextArea txtComment;
    private JButton btnSubmitComment;
    private DefaultTableModel commentModel;

    private JButton btnLogout;

    public CustomerDashboard(Customer customer) {
        this.currentCustomer = customer;
        this.service = new CustomerService();

        setTitle("Customer Dashboard - " + customer.getName());
        setSize(800, 580);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(30, 39, 97));
        topBar.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));

        JLabel lblWelcome = new JLabel("Welcome, " + customer.getName() + "  |  " + customer.getCustomerId());
        lblWelcome.setForeground(Color.WHITE);
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 13));

        btnLogout = new JButton("Logout");
        btnLogout.addActionListener(this);

        topBar.add(lblWelcome, BorderLayout.WEST);
        topBar.add(btnLogout, BorderLayout.EAST);
        add(topBar, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Edit Profile",    buildEditProfileTab());
        tabs.addTab("Service History", buildServiceHistoryTab());
        tabs.addTab("Payment History", buildPaymentHistoryTab());
        tabs.addTab("Feedbacks",       buildFeedbacksTab());
        tabs.addTab("Comments",        buildCommentTab());

        add(tabs, BorderLayout.CENTER);
        setVisible(true);
    }

    private JPanel buildEditProfileTab() {
        JPanel panel = new JPanel(new GridLayout(9, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        txtName       = new JTextField(currentCustomer.getName());
        txtEmail      = new JTextField(currentCustomer.getEmail());
        txtPhone      = new JTextField(currentCustomer.getPhone());
        txtAddress    = new JTextField(currentCustomer.getAddress());
        txtCurrentPwd = new JPasswordField();
        txtNewPwd     = new JPasswordField();
        txtConfirmPwd = new JPasswordField();
        btnSaveProfile = new JButton("Save Changes");
        btnSaveProfile.addActionListener(this);

        panel.add(new JLabel("Full Name:"));
        panel.add(txtName);
        panel.add(new JLabel("Email:"));
        panel.add(txtEmail);
        panel.add(new JLabel("Phone:"));
        panel.add(txtPhone);
        panel.add(new JLabel("Address:"));
        panel.add(txtAddress);
        panel.add(new JLabel("--- Change Password (optional) ---"));
        panel.add(new JLabel(""));
        panel.add(new JLabel("Current Password:"));
        panel.add(txtCurrentPwd);
        panel.add(new JLabel("New Password:"));
        panel.add(txtNewPwd);
        panel.add(new JLabel("Confirm New Password:"));
        panel.add(txtConfirmPwd);
        panel.add(btnSaveProfile);
        panel.add(new JLabel(""));

        return panel;
    }

    private JPanel buildServiceHistoryTab() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        String[] cols = {"Appt ID", "Date", "Time", "Service Type", "Technician ID", "Status"};
        serviceModel = new DefaultTableModel(cols, 0);
        JTable table = new JTable(serviceModel);
        table.setRowHeight(25);
        loadServiceHistory();

        btnRefreshService = new JButton("Refresh");
        btnRefreshService.addActionListener(this);

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(btnRefreshService, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel buildPaymentHistoryTab() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        String[] cols = {"Receipt ID", "Appt ID", "Date", "Service Type", "Amount (RM)", "Method"};
        paymentModel = new DefaultTableModel(cols, 0);
        JTable table = new JTable(paymentModel);
        table.setRowHeight(25);
        loadPaymentHistory();

        btnRefreshPayment = new JButton("Refresh");
        btnRefreshPayment.addActionListener(this);

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(btnRefreshPayment, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel buildFeedbacksTab() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Submit Feedback"));

        cmbFeedbackAppt  = new JComboBox<String>();
        txtFeedback      = new JTextArea(3, 20);
        txtFeedback.setLineWrap(true);
        btnSubmitFeedback = new JButton("Submit Feedback");
        btnSubmitFeedback.addActionListener(this);

        loadFeedbackComboBox();

        formPanel.add(new JLabel("Appointment ID:"));
        formPanel.add(cmbFeedbackAppt);
        formPanel.add(new JLabel("Your Feedback:"));
        formPanel.add(new JScrollPane(txtFeedback));
        formPanel.add(btnSubmitFeedback);
        formPanel.add(new JLabel(""));

        String[] cols = {"Appt ID", "Feedback", "Date"};
        feedbackModel = new DefaultTableModel(cols, 0);
        JTable feedbackTable = new JTable(feedbackModel);
        feedbackTable.setRowHeight(25);
        feedbackTable.getColumnModel().getColumn(1).setPreferredWidth(350);
        loadFeedbacks();

        btnRefreshFeedback = new JButton("Refresh");
        btnRefreshFeedback.addActionListener(this);

        JPanel tablePanel = new JPanel(new BorderLayout(5, 5));
        tablePanel.setBorder(BorderFactory.createTitledBorder("Your Submitted Feedbacks"));
        tablePanel.add(new JScrollPane(feedbackTable), BorderLayout.CENTER);
        tablePanel.add(btnRefreshFeedback, BorderLayout.SOUTH);

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(tablePanel, BorderLayout.CENTER);
        return panel;
    }

    private JPanel buildCommentTab() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Submit a Comment"));

        cmbAppointment   = new JComboBox<String>();
        cmbRole          = new JComboBox<String>(new String[]{"COUNTER_STAFF", "TECHNICIAN"});
        txtTargetId      = new JTextField();
        txtComment       = new JTextArea(3, 20);
        txtComment.setLineWrap(true);
        btnSubmitComment = new JButton("Submit Comment");
        btnSubmitComment.addActionListener(this);

        loadAppointmentComboBox();

        formPanel.add(new JLabel("Appointment ID:"));
        formPanel.add(cmbAppointment);
        formPanel.add(new JLabel("Comment For:"));
        formPanel.add(cmbRole);
        formPanel.add(new JLabel("Staff / Technician ID:"));
        formPanel.add(txtTargetId);
        formPanel.add(new JLabel("Comment (car problem):"));
        formPanel.add(new JScrollPane(txtComment));
        formPanel.add(btnSubmitComment);
        formPanel.add(new JLabel(""));

        String[] cols = {"Appt ID", "For", "Staff ID", "Comment", "Date"};
        commentModel = new DefaultTableModel(cols, 0);
        JTable commentTable = new JTable(commentModel);
        commentTable.setRowHeight(25);
        commentTable.getColumnModel().getColumn(3).setPreferredWidth(250);
        loadMyComments();

        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createTitledBorder("Your Submitted Comments"));
        tablePanel.add(new JScrollPane(commentTable), BorderLayout.CENTER);

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(tablePanel, BorderLayout.CENTER);
        return panel;
    }

    private void loadServiceHistory() {
        serviceModel.setRowCount(0);
        ArrayList<String[]> list = service.getServiceHistory(currentCustomer.getCustomerId());
        if (list.isEmpty()) {
            serviceModel.addRow(new Object[]{"No records", "", "", "", "", ""});
        } else {
            for (String[] row : list) {
                serviceModel.addRow(new Object[]{row[0], row[4], row[5], row[3], row[2], row[6]});
            }
        }
    }

    private void loadPaymentHistory() {
        paymentModel.setRowCount(0);
        ArrayList<String[]> list = service.getPaymentHistory(currentCustomer.getCustomerId());
        if (list.isEmpty()) {
            paymentModel.addRow(new Object[]{"No records", "", "", "", "", ""});
        } else {
            for (String[] row : list) {
                paymentModel.addRow(new Object[]{row[0], row[1], row[3], row[4], row[5], row[6]});
            }
        }
    }

    private void loadFeedbackComboBox() {
        cmbFeedbackAppt.removeAllItems();
        ArrayList<String[]> list = service.getServiceHistory(currentCustomer.getCustomerId());
        if (list.isEmpty()) {
            cmbFeedbackAppt.addItem("No appointments");
        } else {
            for (String[] row : list) {
                cmbFeedbackAppt.addItem(row[0]);
            }
        }
    }

    private void loadFeedbacks() {
    feedbackModel.setRowCount(0);
    ArrayList<String[]> list = service.getFeedbacksByCustomer(currentCustomer.getCustomerId());
    if (list.isEmpty()) {
        feedbackModel.addRow(new Object[]{"No feedbacks yet", "", ""});
    } else {
        for (String[] row : list) {
            feedbackModel.addRow(new Object[]{row[0], row[2], row[3]});
        }
    }
}

    private void loadAppointmentComboBox() {
        cmbAppointment.removeAllItems();
        ArrayList<String[]> list = service.getServiceHistory(currentCustomer.getCustomerId());
        if (list.isEmpty()) {
            cmbAppointment.addItem("No appointments");
        } else {
            for (String[] row : list) {
                cmbAppointment.addItem(row[0]);
            }
        }
    }

    private void loadMyComments() {
        commentModel.setRowCount(0);
        ArrayList<String[]> list = service.getCommentsByCustomer(currentCustomer.getCustomerId());
        if (list.isEmpty()) {
            commentModel.addRow(new Object[]{"No comments yet", "", "", "", ""});
        } else {
            for (String[] row : list) {
                commentModel.addRow(new Object[]{row[0], row[2], row[3], row[4], row[5]});
            }
        }
    }

    private void saveProfile() {
        String name    = txtName.getText().trim();
        String email   = txtEmail.getText().trim();
        String phone   = txtPhone.getText().trim();
        String address = txtAddress.getText().trim();

        if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || address.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required.");
            return;
        }
        if (!email.contains("@") || !email.contains(".")) {
            JOptionPane.showMessageDialog(this, "Please enter a valid email.");
            return;
        }
        if (!phone.matches("\\d{10,11}")) {
            JOptionPane.showMessageDialog(this, "Phone must be 10 or 11 digits.");
            return;
        }

        String currentPwd = new String(txtCurrentPwd.getPassword()).trim();
        String newPwd     = new String(txtNewPwd.getPassword()).trim();
        String confirmPwd = new String(txtConfirmPwd.getPassword()).trim();
        String passwordToSave = currentCustomer.getPassword();

        if (!currentPwd.isEmpty() || !newPwd.isEmpty() || !confirmPwd.isEmpty()) {
            if (!currentPwd.equals(currentCustomer.getPassword())) {
                JOptionPane.showMessageDialog(this, "Current password is wrong.");
                return;
            }
            if (!newPwd.equals(confirmPwd)) {
                JOptionPane.showMessageDialog(this, "New passwords do not match.");
                return;
            }
            if (newPwd.length() < 6) {
                JOptionPane.showMessageDialog(this, "Password must be at least 6 characters.");
                return;
            }
            passwordToSave = newPwd;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Save changes?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        currentCustomer.setName(name);
        currentCustomer.setEmail(email);
        currentCustomer.setPhone(phone);
        currentCustomer.setAddress(address);
        currentCustomer.setPassword(passwordToSave);

        service.updateCustomer(currentCustomer);
        JOptionPane.showMessageDialog(this, "Profile updated successfully.");
        txtCurrentPwd.setText("");
        txtNewPwd.setText("");
        txtConfirmPwd.setText("");
    }

    private void submitFeedbackAction() {
        String appointmentId = (String) cmbFeedbackAppt.getSelectedItem();
        String feedbackText  = txtFeedback.getText().trim();

        if (appointmentId == null || appointmentId.equals("No appointments")) {
            JOptionPane.showMessageDialog(this, "No appointments available.");
            return;
        }
        if (feedbackText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Feedback cannot be empty.");
            return;
        }
        if (service.feedbackExists(appointmentId, currentCustomer.getCustomerId())) {
            JOptionPane.showMessageDialog(this, "You already submitted feedback for this appointment.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Submit this feedback?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        String today = LocalDate.now().toString();

        service.saveFeedback(appointmentId, currentCustomer.getCustomerId(), feedbackText, today);

        JOptionPane.showMessageDialog(this, "Feedback submitted successfully.");
        txtFeedback.setText("");
        loadFeedbacks();
    }

    private void submitCommentAction() {
        String appointmentId = (String) cmbAppointment.getSelectedItem();
        String targetRole    = (String) cmbRole.getSelectedItem();
        String targetId      = txtTargetId.getText().trim();
        String comment       = txtComment.getText().trim();

        if (appointmentId == null || appointmentId.equals("No appointments")) {
            JOptionPane.showMessageDialog(this, "No appointments available.");
            return;
        }
        if (targetId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter the staff or technician ID.");
            return;
        }
        if (comment.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Comment cannot be empty.");
            return;
        }
        if (service.commentExists(appointmentId, currentCustomer.getCustomerId(), targetRole)) {
            JOptionPane.showMessageDialog(this, "You already submitted a comment for this appointment and role.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Submit this comment?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        String today = LocalDate.now().toString();

        service.saveComment(appointmentId, currentCustomer.getCustomerId(),
                    targetRole, targetId, comment, today);

        JOptionPane.showMessageDialog(this, "Comment submitted successfully.");
        txtTargetId.setText("");
        txtComment.setText("");
        loadMyComments();
    }

    public void submitComment(String appointmentId, String comment) {}

    public void viewMyComments() {
        loadMyComments();
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSaveProfile)     saveProfile();
        if (e.getSource() == btnRefreshService)  loadServiceHistory();
        if (e.getSource() == btnRefreshPayment)  loadPaymentHistory();
        if (e.getSource() == btnSubmitFeedback)  submitFeedbackAction();
        if (e.getSource() == btnRefreshFeedback) loadFeedbacks();
        if (e.getSource() == btnSubmitComment)   submitCommentAction();
        if (e.getSource() == btnLogout) {
            int confirm = JOptionPane.showConfirmDialog(this, "Logout?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                dispose();
            }
        }
    }
}

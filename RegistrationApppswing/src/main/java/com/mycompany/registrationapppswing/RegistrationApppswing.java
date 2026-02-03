/*
* click nbfs://nbhost/systemFileSystem/Templates/License-default.text to change this license
*/

package com.mycompany.registrationapppswing;

import javax.swing.*;
import java.awt.*;
        
public class RegistrationApppswing extends JFrame {

    JTextField txtFirstName = new JTextField(15);
    JTextField txtLastName = new JTextField(15);
    JTextField txtEmail = new JTextField(15);
    JTextField txtConfirmEmail = new JTextField(15);
    JPasswordField txtPassword = new JPasswordField(15);
    JPasswordField txtConfirmPassword = new JPasswordField(15);

    JComboBox<String> cbYear = new JComboBox<>();
    JComboBox<String> cbMonth = new JComboBox<>();
    JComboBox<String> cbDay = new JComboBox<>();

    JRadioButton rbMale = new JRadioButton("Male");
    JRadioButton rbFemale = new JRadioButton("Female");

    JRadioButton rbCivil = new JRadioButton("Civil");
    JRadioButton rbCSE = new JRadioButton("Computer Science and Engineering");
    JRadioButton rbElectrical = new JRadioButton("Electrical");
    JRadioButton rbEC = new JRadioButton("Electronics and Communication");
    JRadioButton rbMech = new JRadioButton("Mechanical");

    JTextArea outputArea = new JTextArea(10, 25);

    JButton btnSubmit = new JButton("Submit");
    JButton btnCancel = new JButton("Cancel");

    public RegistrationApppswing() {
        setTitle("New Student Registration Form");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        JLabel title = new JLabel("New Student Registration Form", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        add(title, BorderLayout.NORTH);

        JPanel leftPanel = new JPanel(new GridBagLayout());
        leftPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        int y = 0;
        addRow(leftPanel, gbc, y++, "Student First Name", txtFirstName);
        addRow(leftPanel, gbc, y++, "Student Last Name", txtLastName);
        addRow(leftPanel, gbc, y++, "Email Address", txtEmail);
        addRow(leftPanel, gbc, y++, "Confirm Email Address", txtConfirmEmail);
        addRow(leftPanel, gbc, y++, "Password", txtPassword);
        addRow(leftPanel, gbc, y++, "Confirm Password", txtConfirmPassword);

        // DOB
        gbc.gridx = 0; gbc.gridy = y;
        leftPanel.add(new JLabel("Date of Birth"), gbc);
        gbc.gridx = 1;
        JPanel dobPanel = new JPanel();
        cbYear.addItem("Select Year");
        cbMonth.addItem("Select Month");
        cbDay.addItem("Select Day");
        dobPanel.add(cbYear);
        dobPanel.add(cbMonth);
        dobPanel.add(cbDay);
        leftPanel.add(dobPanel, gbc);
        y++;

        // Gender
        gbc.gridx = 0; gbc.gridy = y;
        leftPanel.add(new JLabel("Gender"), gbc);
        gbc.gridx = 1;
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(rbMale);
        genderGroup.add(rbFemale);
        JPanel genderPanel = new JPanel();
        genderPanel.add(rbMale);
        genderPanel.add(rbFemale);
        leftPanel.add(genderPanel, gbc);
        y++;

        // Department
        gbc.gridx = 0; gbc.gridy = y;
        leftPanel.add(new JLabel("Department"), gbc);
        gbc.gridx = 1;
        ButtonGroup deptGroup = new ButtonGroup();
        deptGroup.add(rbCivil);
        deptGroup.add(rbCSE);
        deptGroup.add(rbElectrical);
        deptGroup.add(rbEC);
        deptGroup.add(rbMech);

        JPanel deptPanel = new JPanel(new GridLayout(5,1));
        deptPanel.add(rbCivil);
        deptPanel.add(rbCSE);
        deptPanel.add(rbElectrical);
        deptPanel.add(rbEC);
        deptPanel.add(rbMech);
        leftPanel.add(deptPanel, gbc);
        y++;

        // Buttons
        gbc.gridx = 1; gbc.gridy = y;
        JPanel btnPanel = new JPanel();
        btnPanel.add(btnSubmit);
        btnPanel.add(btnCancel);
        leftPanel.add(btnPanel, gbc);

        // Right panel
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 20));
        rightPanel.add(new JLabel("Your Data is Below:"), BorderLayout.NORTH);
        outputArea.setEditable(false);
        rightPanel.add(new JScrollPane(outputArea), BorderLayout.CENTER);

        add(leftPanel, BorderLayout.CENTER);
        add(rightPanel, BorderLayout.EAST);

        // Populate sample years/months
        for (int i = 2026; i >= 1950; i--) cbYear.addItem(String.valueOf(i));
        String[] months = {"Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec"};
        for (String m : months) cbMonth.addItem(m);
        for (int i = 1; i <= 31; i++) cbDay.addItem(String.valueOf(i));

        // Example submit action
        btnSubmit.addActionListener(e -> {
            outputArea.append(
                txtFirstName.getText() + " " +
                txtLastName.getText() + " | " +
                txtEmail.getText() + "\n"
            );
        });

        btnCancel.addActionListener(e -> {
            txtFirstName.setText("");
            txtLastName.setText("");
            txtEmail.setText("");
            txtConfirmEmail.setText("");
            txtPassword.setText("");
            txtConfirmPassword.setText("");
            outputArea.setText("");
        });
    }

    private void addRow(JPanel panel, GridBagConstraints gbc, int y,
                        String label, JComponent field) {
        gbc.gridx = 0; gbc.gridy = y;
        panel.add(new JLabel(label), gbc);
        gbc.gridx = 1;
        panel.add(field, gbc);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RegistrationApppswing().setVisible(true));
    }
}

package org.example.Gui;

import org.example.Data.Database;
import org.example.Data.employe;

import javax.swing.*;
import java.awt.*;

public class LoginEmployeed extends JFrame {
    private Database db;

    public LoginEmployeed(Database db) {
    this.db = db;

        setTitle("Login");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // 1. Create a Panel with GridLayout (5 rows for: Name, Password, and Button)
        JPanel input = new JPanel(new GridLayout(5, 2, 10, 10));
        input.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // 2. Add components to the panel
        input.add(new JLabel("Name:"));
        JTextField nameField = new JTextField();
        input.add(nameField);

        input.add(new JLabel("Password:"));
        JPasswordField passwordField = new JPasswordField(); // Use JPasswordField for security
        input.add(passwordField);

        JButton loginBtn = new JButton("Login");
        input.add(new JLabel("")); // Empty placeholder for layout alignment
        input.add(loginBtn);

        // 3. Add the panel to the center of the BorderLayout
        add(input, BorderLayout.CENTER);

        // 4. Logic to find the customer
        loginBtn.addActionListener(e -> {
            String inputName = nameField.getText();
            String inputPass = new String(passwordField.getPassword());

            employe user = null;
            for (employe emp : db.getallemploye()) {
                if (emp.getName().equalsIgnoreCase(inputName) &&
                        emp.getPassword().equals(inputPass)) {
                    user = emp;
                    break;
                }
            }

            if (user != null) {
                JOptionPane.showMessageDialog(this, "Login Successful! Welcome " + user.getName());
                EmployeedPage EmployeedPage = new EmployeedPage(db);
                EmployeedPage.setVisible(true);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Name or Password.");
            }
        });
    }
}
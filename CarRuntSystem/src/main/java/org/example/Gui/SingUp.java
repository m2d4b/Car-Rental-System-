package org.example.Gui;
import org.example.Data.Database;

import javax.swing.*;
import java.awt.*;

public class SingUp extends JFrame {
    public SingUp(Database db) {
        setTitle("Sign Up");
        setSize(500, 250);
        setLayout(new GridLayout(5, 1, 10, 10));        setLocationRelativeTo(null);

        add(new JLabel(" Name:"));
        JTextField nameField = new JTextField();
        add(nameField);

        // --- PHONE ---
        add(new JLabel(" Phone Number:"));
        JTextField phoneField = new JTextField();
        add(phoneField);

        // --- PASSWORD ---
        add(new JLabel(" Password:"));
        JPasswordField passwordField = new JPasswordField(); // Use JPasswordField for dots
        add(passwordField);

        // --- BUTTONS ---
        JButton saveBtn = new JButton("Save Customer");
        add(new JLabel("")); // Empty cell for alignment
        add(saveBtn);

        saveBtn.addActionListener(e -> {
            String name = nameField.getText();
            String phone = phoneField.getText();
            // Get password correctly from JPasswordField
            String password = new String(passwordField.getPassword());

            if (!name.isEmpty() && !phone.isEmpty() && !password.isEmpty()) {
                // Ensure your Database.java addCustomer method accepts these 3 strings
                db.addCustomer( name, phone, password);

                JOptionPane.showMessageDialog(this, "Customer added to Database!");
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Please fill all fields!");
            }
        });
    }
}
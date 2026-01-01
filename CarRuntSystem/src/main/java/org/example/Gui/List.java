package org.example.Gui;
import org.example.Data.Car;
import org.example.Data.Database;

import javax.swing.*;
import java.awt.*;

public class List extends JFrame {
    Database db;

    JTextArea displayArea ;

    public List(Database db) {
        this.db = db;


        setTitle("Car Rental System");
        setSize(750, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(20, 20));
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());
        JTextArea displayArea;

        JButton btnLogIn = new JButton("Log In");
        JButton btnSignUp = new JButton("Sign Up");

        buttonPanel.add(btnLogIn);
        buttonPanel.add(btnSignUp);
        add(buttonPanel, BorderLayout.SOUTH);

        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        displayArea.setText("");
        displayArea.append("ID    | Model           | Price   | Status\n");
        displayArea.append("--------------------------------------------------\n");

        for (Car c : db.getAllCars()) {
            String status = c.isAvailable() ? "Available" : "Rented";
            String line = String.format("%-5d | %-15s | $%-6.2f | %s\n", c.getId(), c.getModel(), c.getPrice(), status);
            displayArea.append(line);
        }
        btnLogIn.addActionListener(e -> {
            Login signInPage = new Login(db);
            signInPage.setVisible(true);
        });
        btnSignUp.addActionListener(e -> {
            SingUp singUpPage = new SingUp(db);
            singUpPage.setVisible(true);

        });

    }





}



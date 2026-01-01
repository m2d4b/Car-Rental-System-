package org.example.Gui;
import org.example.Data.Car;
import org.example.Data.Database;

import javax.swing.*;
import java.awt.*;

public class CarRentalGUI extends JFrame {

Database db ;
String username ;
    JTextArea displayArea;
    JTextField idField;
    JTextField daysField;

    public CarRentalGUI(Database db ,String user) {
    this.db=db;
    this.username=user;
        setTitle("Car Rental System");
        setSize(750, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(20, 20));

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(8, 1, 10, 10));

        inputPanel.add(new JLabel("Car ID:"));
        idField = new JTextField();
        inputPanel.add(idField);

        inputPanel.add(new JLabel("Days:"));
        daysField = new JTextField();
        inputPanel.add(daysField);

        JButton rentBtn = new JButton("Rent");
        inputPanel.add(rentBtn);

        JButton returnBtn = new JButton("Return");
        inputPanel.add(returnBtn);


        JPanel leftContainer = new JPanel();
        leftContainer.add(inputPanel);
        add(leftContainer, BorderLayout.WEST);

        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        rentBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                int days = Integer.parseInt(daysField.getText());

                Car foundCar = null;
                for (Car c : db.getAllCars()) {
                    if (c.getId() == id) foundCar = c; //
                }

                if (foundCar != null && foundCar.isAvailable()) { //
                    foundCar.setAvailable(false); //
                    double total = foundCar.getPrice() * days; //

                    db.addPaymentRecord(user, foundCar.getModel(), String.valueOf(total));
                    JOptionPane.showMessageDialog(this, "Success! \nTotal Price: $" + total);
                    generateAllPaymentsXML(foundCar.getModel(), total);

                    refreshList();
                } else {
                    JOptionPane.showMessageDialog(this, "Car not available or wrong ID.");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Please check your inputs (ID and Days must be numbers).");
            }
        });

        // --- RETURN LOGIC ---
        returnBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());

                Car foundCar = null;
                for (Car c : db.getAllCars()) {
                    if (c.getId() == id) foundCar = c;
                }

                if (foundCar != null && !foundCar.isAvailable()) {
                    foundCar.setAvailable(true);
                    JOptionPane.showMessageDialog(this, "Car Returned.");
                    refreshList();
                } else {
                    JOptionPane.showMessageDialog(this, "Error: Car is not currently rented.");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Please Enter a valid Car ID.");
            }
        });



        refreshList();
    }

    private void refreshList() {
        displayArea.setText("");
        displayArea.append("ID    | Model           | Price   | Status\n");
        displayArea.append("--------------------------------------------------\n");

        for (Car c : db.getAllCars()) {
            String status = c.isAvailable() ? "Available" : "Rented";
            String line = String.format("%-5d | %-15s | $%-6.2f | %s\n", c.getId(), c.getModel(), c.getPrice(), status);
            displayArea.append(line);
        }
    }
    // Inside CarRentalGUI.java
    private void generateAllPaymentsXML(String carModel, double amount) {
        java.io.File file = new java.io.File("all_payments.xml");
        java.util.List<String> lines = new java.util.ArrayList<>();

        // 1. If file exists, read existing lines to "insert" before the end
        if (file.exists()) {
            try (java.util.Scanner scanner = new java.util.Scanner(file)) {
                while (scanner.hasNextLine()) {
                    String line = scanner.nextLine();
                    if (!line.equals("</payment_history>")) { // Don't add the closing tag yet
                        lines.add(line);
                    }
                }
            } catch (java.io.FileNotFoundException e) {
                e.printStackTrace();
            }
        } else {
            // Start a new valid XML structure
            lines.add("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
            lines.add("<payment_history>");
        }

        // 2. Add the new transaction data
        lines.add("    <transaction>");
        lines.add("        <customer_name>" + this.username + "</customer_name>");
        lines.add("        <car_model>" + carModel + "</car_model>");
        lines.add("        <total_paid>" + amount + "</total_paid>");
        lines.add("        <timestamp>" + new java.util.Date() + "</timestamp>");
        lines.add("    </transaction>");

        // 3. Close the root tag
        lines.add("</payment_history>");

        // 4. Write everything back to the file
        try (java.io.PrintWriter out = new java.io.PrintWriter(new java.io.FileWriter(file, false))) {
            for (String l : lines) {
                out.println(l);
            }
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
    }
}

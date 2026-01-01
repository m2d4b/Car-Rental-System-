package org.example.Gui;

import org.example.Data.Car;
import org.example.Data.Database;

import javax.swing.*;
import java.awt.*;

public class EmployeedPage extends JFrame {
    private JTextArea displayArea;
    private JTextField idField;
    private JTextField CarNameField;
    private JTextField priceField;

    private Database db;

    public EmployeedPage(Database db) {
        this.db = db;

        setTitle("Car Rental System");
        setSize(750, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(20, 20));

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(8, 1, 10, 10));

        inputPanel.add(new JLabel("Car ID:"));
        idField = new JTextField();
        inputPanel.add(idField);

        inputPanel.add(new JLabel("Car Name:"));
        CarNameField = new JTextField();
        inputPanel.add(CarNameField);

        inputPanel.add(new JLabel("Price:"));
        priceField = new JTextField();
        inputPanel.add(priceField);

        JButton AddNewCarBtn = new JButton("Add New Car");
        inputPanel.add(AddNewCarBtn);

        JButton DeleteBtn = new JButton("Delete");
        inputPanel.add(DeleteBtn);

        JButton Backbtn = new JButton("back");
        inputPanel.add(Backbtn);

        JPanel leftContainer = new JPanel();
        leftContainer.add(inputPanel);
        add(leftContainer, BorderLayout.WEST);

        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        refreshList();

        AddNewCarBtn.addActionListener(e -> {
            try {
                String name = CarNameField.getText().trim();
                int id = Integer.parseInt(idField.getText().trim());
                double price = Double.parseDouble(priceField.getText().trim());

                boolean exists = false;
                for (Car c : db.getAllCars()) {
                    if (c.getId() == id) {
                        exists = true;
                        break;
                    }
                }

                if (exists) {
                    JOptionPane.showMessageDialog(this, "ID already exists!");
                } else if (!name.isEmpty() && id > 0 && price > 0) {
                    db.addCar(id, name, price);
                    JOptionPane.showMessageDialog(this, "Car added to Database!");
                    refreshList();
                } else {
                    JOptionPane.showMessageDialog(this, "Please fill all fields correctly!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid numbers for ID and Price.");
            }
        });
   DeleteBtn.addActionListener(e -> {
        try {
            // 1. Get the ID from the text field
            int id = Integer.parseInt(idField.getText().trim());
            Car carToRemove = null;

            // 2. Search for the car in the database
            for (Car c : db.getAllCars()) {
                if (c.getId() == id) {
                    carToRemove = c;
                    break;
                }
            }

            // 3. Remove if found, otherwise show error
            if (carToRemove != null) {
                db.getAllCars().remove(carToRemove);
                JOptionPane.showMessageDialog(this, "Car deleted successfully!");

                // 4. Important: Update the UI to show the new list
                refreshList();

                // Clear input field after success
                idField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Car ID not found.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid numeric Car ID.");
        }
    });
   Backbtn.addActionListener(e -> {
       MainScrean MainScrean = new MainScrean(db);
       MainScrean.setVisible(true);
   });
    }
    private void refreshList() {
        displayArea.setText(""); // Clear current text
        displayArea.append("ID    | Model           | Price   | Status\n");
        displayArea.append("--------------------------------------------------\n");

        for (Car c : db.getAllCars()) {
            String status = c.isAvailable() ? "Available" : "Rented";
            String line = String.format("%-5d | %-15s | $%-6.2f | %s\n",
                    c.getId(), c.getModel(), c.getPrice(), status);
            displayArea.append(line);
        }

    }
}
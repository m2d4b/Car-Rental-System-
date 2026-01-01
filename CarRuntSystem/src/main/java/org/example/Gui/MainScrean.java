package org.example.Gui;

import org.example.Data.Database;

import javax.swing.*;
import java.awt.*;

public class MainScrean extends JFrame {
    public MainScrean(Database db) {
        super("Car Rental System");
        setSize(750, 450);
        setLayout(new GridLayout(4, 2, 10, 10));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton btnSignIn = new JButton("Log In");
        JButton btnSignUp = new JButton("Sign Up");
        JButton btnList = new JButton("List");
        JButton btnEmopled = new JButton("Only Emopled");

        add(btnSignIn);
        add(btnSignUp);
        add(btnList);
        add(btnEmopled);

        btnSignIn.addActionListener(e -> {
            Login signInPage = new Login(db);
            signInPage.setVisible(true);
        });
        btnSignUp.addActionListener(e -> {
            SingUp singUpPage = new SingUp(db);
            singUpPage.setVisible(true);

        });
        btnList.addActionListener(e -> {
            org.example.Gui.List list = new List(db);
            list.setVisible(true);
        });
        btnEmopled.addActionListener(e -> {
            LoginEmployeed loginPage = new LoginEmployeed(db);
            loginPage.setVisible(true);
        });


    }
}
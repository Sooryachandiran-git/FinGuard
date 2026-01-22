package com.fintech.monitoring.Gui;

import com.fintech.monitoring.Authentication.LoginService;
import com.fintech.monitoring.Data_Base.DatabaseManager;
import com.fintech.monitoring.Model.UserModel;

import javax.swing.*;

public class LoginWindow extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private LoginService loginService;
    private String mongoConnectionString;

    public LoginWindow(String mongoConnectionString) {
        this.mongoConnectionString = mongoConnectionString;
        loginService = new LoginService(new DatabaseManager(mongoConnectionString));

        setTitle("FinTech Monitoring - Login");
        setSize(400, 250);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(50, 50, 100, 25);
        add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(150, 50, 180, 25);
        add(usernameField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(50, 90, 100, 25);
        add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(150, 90, 180, 25);
        add(passwordField);

        loginButton = new JButton("Login");
        loginButton.setBounds(150, 140, 100, 30);
        add(loginButton);

        loginButton.addActionListener(e -> handleLogin());
    }

    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter username and password", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        UserModel user = loginService.login(username, password);

        if (user != null) {
            JOptionPane.showMessageDialog(this, "Login successful as " + user.getRole(), "Success", JOptionPane.INFORMATION_MESSAGE);

            if (user.getRole().equalsIgnoreCase("manager")) {
                new ManagerDashboardWindow(user, mongoConnectionString).setVisible(true);
            } else {
                new EmployeeDashboardWindow(user, mongoConnectionString).setVisible(true);
            }

            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid credentials", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        String mongoConnectionString = "YOUR_MONGODB_CONNECTION_STRING_HERE";

        SwingUtilities.invokeLater(() -> {
            LoginWindow window = new LoginWindow(mongoConnectionString);
            window.setVisible(true);
        });
    }
}

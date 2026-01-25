package com.fintech.monitoring.ui;

import com.fintech.monitoring.Gui.LoginWindow;
import javax.swing.*;
import java.awt.*;

/**
 * The landing dashboard shown when the application starts.
 * It displays a title and two large buttons – one for the Manager portal
 * and one for the Employee portal. Clicking either button opens the common
 * {@link LoginWindow} where the user authenticates. After a successful login
 * the appropriate dashboard (ManagerDashboardWindow or EmployeeDashboardWindow)
 * is displayed – this logic already lives inside {@code LoginWindow}.
 */
public class MainDashboard extends JFrame {
    private final String mongoConnectionString;

    public MainDashboard(String mongoConnectionString) {
        this.mongoConnectionString = mongoConnectionString;
        UIUtils.applyLightTheme();
        initUI();
    }

    private void initUI() {
        setTitle("FinTech Monitoring – Main Dashboard");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("FinTech Monitoring System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        add(titleLabel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 2, 20, 0));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        JButton managerBtn = new JButton("Manager Portal");
        managerBtn.setFont(new Font("SansSerif", Font.PLAIN, 18));
        managerBtn.addActionListener(e -> openLoginWindow());

        JButton employeeBtn = new JButton("Employee Portal");
        employeeBtn.setFont(new Font("SansSerif", Font.PLAIN, 18));
        employeeBtn.addActionListener(e -> openLoginWindow());

        buttonPanel.add(managerBtn);
        buttonPanel.add(employeeBtn);
        add(buttonPanel, BorderLayout.CENTER);
    }

    private void openLoginWindow() {
        // Reuse the existing LoginWindow – it will decide which dashboard to show
        // based on the authenticated user's role.
        LoginWindow login = new LoginWindow(mongoConnectionString);
        login.setVisible(true);
    }
}

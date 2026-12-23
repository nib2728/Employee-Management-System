package view;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {

    private JPanel mainContent;
    private CardLayout cardLayout;

    public AdminDashboard() {

        setTitle("Employee Management System - Admin");
        setSize(1200, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());


        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(230, 750));
        sidebar.setBackground(new Color(25, 35, 55));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("  EMS ADMIN");
        logo.setFont(new Font("Arial", Font.BOLD, 22));
        logo.setForeground(Color.WHITE);
        logo.setBorder(BorderFactory.createEmptyBorder(25, 10, 35, 10));

        sidebar.add(logo);


        String[] menuItems = {
                "Dashboard",
                "Employees",
                "Departments",
                "Attendance",
                "Leave Management",
                "Salary & Payslips",
                "Reports",
                "Logout"
        };

        for (String item : menuItems) {

            JButton button = new JButton(item);

            button.setMaximumSize(new Dimension(230, 50));
            button.setPreferredSize(new Dimension(230, 50));
            button.setAlignmentX(Component.CENTER_ALIGNMENT);

            button.setBackground(new Color(25, 35, 55));
            button.setForeground(Color.WHITE);
            button.setFont(new Font("Arial", Font.PLAIN, 15));

            button.setBorderPainted(false);
            button.setFocusPainted(false);
            button.setHorizontalAlignment(SwingConstants.LEFT);

            button.addActionListener(e -> {

                if (item.equals("Logout")) {

                    int choice = JOptionPane.showConfirmDialog(
                            this,
                            "Are you sure you want to logout?",
                            "Logout",
                            JOptionPane.YES_NO_OPTION
                    );

                    if (choice == JOptionPane.YES_OPTION) {
                        dispose();
                        new LoginFrame();
                    }

                } else {

                    showSection(item);

                }

            });

            sidebar.add(button);
        }

        add(sidebar, BorderLayout.WEST);

        cardLayout = new CardLayout();
        mainContent = new JPanel(cardLayout);

        mainContent.add(createDashboardPanel(), "Dashboard");

        for (String item : menuItems) {

            if (!item.equals("Dashboard") && !item.equals("Logout")) {

                JPanel panel = new JPanel(new BorderLayout());

                JLabel title = new JLabel(item, SwingConstants.CENTER);
                title.setFont(new Font("Arial", Font.BOLD, 28));

                panel.add(title, BorderLayout.CENTER);

                mainContent.add(panel, item);
            }
        }

        add(mainContent, BorderLayout.CENTER);

        setVisible(true);
    }


    private JPanel createDashboardPanel() {

        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBackground(new Color(245, 247, 250));

        panel.setBorder(
                BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );


        JLabel welcome = new JLabel("Welcome, Administrator!");
        welcome.setFont(new Font("Arial", Font.BOLD, 26));

        panel.add(welcome, BorderLayout.NORTH);

        // Statistics Cards
        JPanel cardsPanel = new JPanel(new GridLayout(1, 4, 15, 15));
        cardsPanel.setOpaque(false);

        cardsPanel.add(createCard("Total Employees", "0"));
        cardsPanel.add(createCard("Departments", "0"));
        cardsPanel.add(createCard("Present Today", "0"));
        cardsPanel.add(createCard("Pending Leaves", "0"));

        panel.add(cardsPanel, BorderLayout.CENTER);

        // Bottom Section
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(Color.WHITE);

        bottomPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        JLabel activityTitle = new JLabel("System Overview");
        activityTitle.setFont(new Font("Arial", Font.BOLD, 20));

        JLabel description = new JLabel(
                "Manage employees, departments, attendance, leaves and salaries."
        );

        description.setFont(new Font("Arial", Font.PLAIN, 15));

        bottomPanel.add(activityTitle, BorderLayout.NORTH);
        bottomPanel.add(description, BorderLayout.CENTER);

        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }

    // Create Statistics Card
    private JPanel createCard(String title, String value) {

        JPanel card = new JPanel(new BorderLayout(10, 10));

        card.setBackground(Color.WHITE);

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(225, 225, 225)
                        ),
                        BorderFactory.createEmptyBorder(20, 15, 20, 15)
                )
        );

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 30));
        valueLabel.setForeground(new Color(41, 98, 255));

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    // Navigate Between Sections
    private void showSection(String section) {

        cardLayout.show(mainContent, section);

    }
}
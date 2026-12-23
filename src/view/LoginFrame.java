package view;

import javax.swing.*;
import java.awt.*;
import dao.UserDAO;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;

    public LoginFrame() {

        setTitle("Employee Management System - Login");
        setSize(450, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);


        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridBagLayout());
        mainPanel.setBackground(new Color(245, 247, 250));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 20, 10, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;


        JLabel title = new JLabel("EMPLOYEE MANAGEMENT SYSTEM");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setHorizontalAlignment(SwingConstants.CENTER);

        gbc.gridx = 0;
        gbc.gridy = 0;
        mainPanel.add(title, gbc);


        JLabel welcome = new JLabel("Welcome Back!");
        welcome.setFont(new Font("Arial", Font.BOLD, 22));
        welcome.setHorizontalAlignment(SwingConstants.CENTER);

        gbc.gridy = 1;
        mainPanel.add(welcome, gbc);


        JLabel usernameLabel = new JLabel("Username");
        gbc.gridy = 2;
        mainPanel.add(usernameLabel, gbc);

        usernameField = new JTextField(20);
        gbc.gridy = 3;
        mainPanel.add(usernameField, gbc);


        JLabel passwordLabel = new JLabel("Password");
        gbc.gridy = 4;
        mainPanel.add(passwordLabel, gbc);

        passwordField = new JPasswordField(20);
        gbc.gridy = 5;
        mainPanel.add(passwordField, gbc);


        loginButton = new JButton("LOGIN");
        loginButton.setBackground(new Color(41, 98, 255));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));



        gbc.gridy = 6;
        mainPanel.add(loginButton, gbc);


        loginButton.addActionListener(e -> {

            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            UserDAO userDAO = new UserDAO();

            String role = userDAO.login(username, password);

            if (role != null) {

                if (role.equalsIgnoreCase("ADMIN")) {

                    dispose();
                    new AdminDashboard();

                } else {

                    JOptionPane.showMessageDialog(this,
                            "Dashboard for " + role + " is not available yet.");

                }

            }

            else {

                JOptionPane.showMessageDialog(this,
                        "Invalid username or password!");

            }

        });


        add(mainPanel);

        setVisible(true);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(LoginFrame::new);

    }
}

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class LoginFrame extends JFrame {

    private JTextField userIdField;
    private JPasswordField passwordField;

    public LoginFrame() {

        setTitle("Jahangirnagar University Course Registration System");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);


        JPanel panel = new JPanel(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("JAHANGIRNAGAR UNIVERSITY COURSE REGISTRATION");

        titleLabel.setFont(new Font("Arial", Font.BOLD, 18)
        );

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;

        panel.add(titleLabel, gbc);

        gbc.gridwidth = 1;

        JLabel idLabel = new JLabel("User ID:");

        gbc.gridx = 0;
        gbc.gridy = 1;

        panel.add(idLabel, gbc);

        userIdField = new JTextField(15);

        gbc.gridx = 1;
        panel.add(userIdField, gbc);

        JLabel passwordLabel = new JLabel("Password:");

        gbc.gridx = 0;
        gbc.gridy = 2;

        panel.add(passwordLabel, gbc);

        passwordField = new JPasswordField(15);

        gbc.gridx = 1;
        panel.add(passwordField, gbc);

        JButton loginButton = new JButton("Login");

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;

        panel.add(loginButton, gbc);

        loginButton.addActionListener(e -> login()
        );

        JButton registerButton = new JButton("Register");

        gbc.gridy = 4;

        panel.add(registerButton, gbc);

        registerButton.addActionListener(e -> {

            new RegistrationFrame().setVisible(true);
            dispose();

        });

        JButton forgotButton = new JButton("Forgot Password?");

        gbc.gridy = 5;

        panel.add(forgotButton, gbc);

        forgotButton.addActionListener(e -> forgotPassword()
        );

        add(panel);
    }

    private void login() {

        try {

            int userId = Integer.parseInt(userIdField.getText());

            String password = new String(passwordField.getPassword());

            for (User user : ConsoleApp.users) {

                if (user.getUserId() == userId && user.getPassword().equals(password)) {

                    JOptionPane.showMessageDialog(this, "Login successful!");

                    if (user instanceof Admin) {

                        Admin admin = (Admin) user;

                        new AdminDashboard(admin).setVisible(true);
                        dispose();

                    } else if (user instanceof Student) {

                        Student student = (Student) user;

                        new StudentDashboard(student).setVisible(true);

                        dispose();
                    }

                    return;
                }
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid User ID or Password!",
                    "Login Error",
                    JOptionPane.ERROR_MESSAGE
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "User ID must be a number.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void forgotPassword() {

        String userIdText = JOptionPane.showInputDialog(
                        this,
                        "Enter your User ID:"
                );

        if (userIdText == null) {
            return;
        }

        String email = JOptionPane.showInputDialog(
                        this,
                        "Enter your Email:"
                );

        if (email == null) {
            return;
        }

        try {

            int userId = Integer.parseInt(
                            userIdText.trim()
                    );

            User foundUser = null;

            for (User user : ConsoleApp.users) {

                if (user.getUserId() == userId && user.getEmail().equalsIgnoreCase(email.trim())) {

                    foundUser = user;
                    break;
                }
            }

            if (foundUser == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "User ID or Email is incorrect.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            JPasswordField newPasswordField = new JPasswordField();

            int result = JOptionPane.showConfirmDialog(
                            this,
                            newPasswordField,
                            "Enter New Password",
                            JOptionPane.OK_CANCEL_OPTION
                    );

            if (result != JOptionPane.OK_OPTION) {
                return;
            }

            String newPassword = new String(newPasswordField.getPassword()
                    );

            if (newPassword.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Password cannot be empty."
                );

                return;
            }

            foundUser.setPassword(newPassword);

            DataManager.saveUsers(
                    ConsoleApp.users
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Password changed successfully!"
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "User ID must be a number.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public static void main(String[] args) {

        ConsoleApp.users.clear();
        ConsoleApp.courses.clear();

        DataManager.loadUsers(
                ConsoleApp.users
        );

        DataManager.loadCourses(
                ConsoleApp.courses
        );

        ArrayList<Student> students =
                new ArrayList<>();

        for (User user : ConsoleApp.users) {

            if (user instanceof Student) {
                students.add((Student) user);
            }
        }

        DataManager.loadEnrollments(
                students,
                ConsoleApp.courses
        );

        ConsoleApp.history.loadHistory();

        SwingUtilities.invokeLater(() -> {

            LoginFrame frame =
                    new LoginFrame();

            frame.setVisible(true);

        });
    }
}
import javax.swing.*;
import java.awt.*;

public class RegistrationFrame extends JFrame {

    private JTextField userIdField;
    private JTextField nameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JComboBox<String> roleBox;

    public RegistrationFrame() {

        setTitle("User Registration");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("USER REGISTRATION");

        titleLabel.setFont(new Font("Arial", Font.BOLD, 20)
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


        JLabel nameLabel = new JLabel("Name:");

        gbc.gridx = 0;
        gbc.gridy = 2;

        panel.add(nameLabel, gbc);

        nameField = new JTextField(15);

        gbc.gridx = 1;

        panel.add(nameField, gbc);


        JLabel emailLabel = new JLabel("Email:");

        gbc.gridx = 0;
        gbc.gridy = 3;

        panel.add(emailLabel, gbc);

        emailField = new JTextField(15);

        gbc.gridx = 1;

        panel.add(emailField, gbc);


        JLabel passwordLabel = new JLabel("Password:");

        gbc.gridx = 0;
        gbc.gridy = 4;

        panel.add(passwordLabel, gbc);

        passwordField = new JPasswordField(15);

        gbc.gridx = 1;

        panel.add(passwordField, gbc);


        JLabel roleLabel = new JLabel("Role:");

        gbc.gridx = 0;
        gbc.gridy = 5;

        panel.add(roleLabel, gbc);

        String[] roles = {
                "Student",
                "Admin"
        };

        roleBox = new JComboBox<>(roles);

        gbc.gridx = 1;

        panel.add(roleBox, gbc);


        JButton registerButton = new JButton("Register");

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;

        panel.add(registerButton, gbc);

        registerButton.addActionListener(
                e -> registerUser()
        );


        JButton backButton = new JButton("Back to Login");

        gbc.gridy = 7;

        panel.add(backButton, gbc);

        backButton.addActionListener(e -> {

            new LoginFrame().setVisible(true);
            dispose();

        });

        add(panel);
    }


    private void registerUser() {

        try {

            int userId =
                    Integer.parseInt(userIdField.getText()
                    );

            String name = nameField.getText().trim();

            String email = emailField.getText().trim();

            String password = new String(passwordField.getPassword());

            String role = (String) roleBox.getSelectedItem();


            if (name.isEmpty() ||
                    email.isEmpty() ||
                    password.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please fill all fields."
                );

                return;
            }


            for (User user : ConsoleApp.users) {

                if (user.getUserId() == userId) {

                    JOptionPane.showMessageDialog(
                            this,
                            "User ID already exists."
                    );

                    return;
                }
            }


            User newUser;

            if (role.equals("Admin")) {

                newUser = new Admin(userId, name, email, password);

            } else {

                newUser = new Student(userId, name, email, password);
            }


            ConsoleApp.users.add(newUser);

            DataManager.saveUsers(
                    ConsoleApp.users
            );


            JOptionPane.showMessageDialog(
                    this,
                    "Registration successful!"
            );


            new LoginFrame().setVisible(true);
            dispose();


        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "User ID must be a number."
            );
        }
    }
}
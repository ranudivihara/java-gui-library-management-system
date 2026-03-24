package gui;

import service.UserService;
import model.User;
import javax.swing.*;

public class CreateCashierFrame extends JFrame {
    private UserService userService;
    private ManagerFrame parent;

    private JTextField nameField;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton createButton, backButton;

    public CreateCashierFrame(ManagerFrame parent, UserService userService) {
        this.parent = parent;
        this.userService = userService;

        setTitle("Create Cashier Account");
        setSize(400, 250);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(30, 30, 100, 25);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(140, 30, 200, 25);
        add(nameField);

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(30, 70, 100, 25);
        add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(140, 70, 200, 25);
        add(usernameField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(30, 110, 100, 25);
        add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(140, 110, 200, 25);
        add(passwordField);

        createButton = new JButton("Create");
        createButton.setBounds(140, 150, 80, 30);
        add(createButton);

        backButton = new JButton("Back");
        backButton.setBounds(30, 150, 80, 30);
        add(backButton);

        createButton.addActionListener(e -> {
            String name = nameField.getText().trim();
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());

            if(name.isEmpty() || username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields");
                return;
            }

            userService.addUser(new User(name, username, password, "Cashier"));
            JOptionPane.showMessageDialog(this, "Cashier account created successfully");

            // Clear fields
            nameField.setText("");
            usernameField.setText("");
            passwordField.setText("");
        });

        backButton.addActionListener(e -> {
            dispose();
            parent.setVisible(true);
        });
    }
}

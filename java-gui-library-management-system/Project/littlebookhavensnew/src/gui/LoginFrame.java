package gui;

import model.User;
import service.UserService;
import service.BookService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private UserService userService;
    private BookService bookService;

    public LoginFrame(UserService userService, BookService bookService) {
        this.userService = userService;
        this.bookService = bookService;

        setTitle("Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(350, 200);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 2, 10, 10));

        add(new JLabel("Username:"));
        usernameField = new JTextField();
        add(usernameField);

        add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        add(passwordField);

        JButton loginBtn = new JButton("Login");
        add(loginBtn);

        JButton exitBtn = new JButton("Exit");
        add(exitBtn);

        loginBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText().trim();
                String password = new String(passwordField.getPassword());

                User user = userService.validateUser(username, password);

                if (user != null) {
                    JOptionPane.showMessageDialog(LoginFrame.this, "Welcome " + user.getName());
                    dispose();
                    if (user.getRole().equalsIgnoreCase("manager")) {
                        new ManagerFrame(user, userService, bookService).setVisible(true);
                    } else if (user.getRole().equalsIgnoreCase("cashier")) {
                        new CashierFrame(user, bookService).setVisible(true);
                    }
                } else {
                    JOptionPane.showMessageDialog(LoginFrame.this, "Invalid username or password.", "Login Failed", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        exitBtn.addActionListener(e -> System.exit(0));
    }

    public static void main(String[] args) {
        UserService userService = new UserService();
        BookService bookService = new BookService();
        SwingUtilities.invokeLater(() -> {
            new LoginFrame(userService, bookService).setVisible(true);
        });
    }
}

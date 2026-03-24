package gui;

import model.User;
import service.UserService;
import service.BookService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ManagerFrame extends JFrame {
    private User loggedInUser;
    private UserService userService;
    private BookService bookService;

    public ManagerFrame(User user, UserService userService, BookService bookService) {
        this.loggedInUser = user;
        this.userService = userService;
        this.bookService = bookService;

        setTitle("Manager Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 200);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 1, 10, 10));

        JButton manageBooksBtn = new JButton("Manage Books");
        JButton createCashierBtn = new JButton("Create Cashier Account");
        JButton logoutBtn = new JButton("Logout");

        add(manageBooksBtn);
        add(createCashierBtn);
        add(logoutBtn);

        manageBooksBtn.addActionListener(e -> {
            new ManageBooksFrame(this, bookService).setVisible(true);
            this.setVisible(false);
        });

        createCashierBtn.addActionListener(e -> {
            new CreateCashierFrame(this, userService).setVisible(true);
            this.setVisible(false);
        });

        logoutBtn.addActionListener(e -> {
            dispose();
            new LoginFrame(userService, bookService).setVisible(true);
        });
    }
}

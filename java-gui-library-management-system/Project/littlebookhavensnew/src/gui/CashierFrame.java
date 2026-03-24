package gui;

import model.User;
import service.BookService;

import javax.swing.*;
import java.awt.*;

public class CashierFrame extends JFrame {
    private User loggedInUser;
    private BookService bookService;

    public CashierFrame(User user, BookService bookService) {
        this.loggedInUser = user;
        this.bookService = bookService;

        setTitle("Cashier Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 150);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(2, 1, 10, 10));

        JButton manageBooksBtn = new JButton("Manage Books");
        JButton logoutBtn = new JButton("Logout");

        add(manageBooksBtn);
        add(logoutBtn);

        manageBooksBtn.addActionListener(e -> {
            new ManageBooksFrame(this, bookService).setVisible(true);
            this.setVisible(false);
        });

        logoutBtn.addActionListener(e -> {
            dispose();
            new LoginFrame(new service.UserService(), bookService).setVisible(true);
        });
    }
}

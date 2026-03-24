package gui;

import service.BookService;

import javax.swing.*;
import java.awt.*;

public class ManageBooksFrame extends JFrame {
    private JFrame parent;
    private BookService bookService;

    public ManageBooksFrame(JFrame parent, BookService bookService) {
        this.parent = parent;
        this.bookService = bookService;

        setTitle("Manage Books");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setSize(350, 200);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 1, 10, 10));

        JButton addBookBtn = new JButton("Add Book");
        JButton viewBooksBtn = new JButton("View Books");
        JButton searchBookBtn = new JButton("Search Book");
        JButton backBtn = new JButton("Back");

        add(addBookBtn);
        add(viewBooksBtn);
        add(searchBookBtn);
        add(backBtn);

        addBookBtn.addActionListener(e -> {
            new AddBookFrame(bookService, this).setVisible(true); 
            this.setVisible(false);
        });

        viewBooksBtn.addActionListener(e -> {
            new ViewBooksFrame(bookService, this).setVisible(true);
            this.setVisible(false);
        });

        searchBookBtn.addActionListener(e -> {
            new SearchBookFrame(bookService, this).setVisible(true);
            this.setVisible(false);
        });

        backBtn.addActionListener(e -> {
            this.dispose();
            parent.setVisible(true);
        });
    }
}

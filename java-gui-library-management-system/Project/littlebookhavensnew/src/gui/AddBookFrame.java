package gui;

import service.BookService;
import model.Book;
import javax.swing.*;
import java.awt.event.*;

public class AddBookFrame extends JFrame {
    private BookService bookService;
    private JFrame parent;

    private JTextField titleField;
    private JTextField authorField;
    private JComboBox<String> genreComboBox;
    private JTextField priceField;
    private JButton addButton, backButton;

    public AddBookFrame(BookService bookService, JFrame parent) {
        this.bookService = bookService;
        this.parent = parent;

        setTitle("Add Book");
        setSize(400, 300);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel titleLabel = new JLabel("Title:");
        titleLabel.setBounds(30, 30, 100, 25);
        add(titleLabel);

        titleField = new JTextField();
        titleField.setBounds(140, 30, 200, 25);
        add(titleField);

        JLabel authorLabel = new JLabel("Author:");
        authorLabel.setBounds(30, 70, 100, 25);
        add(authorLabel);

        authorField = new JTextField();
        authorField.setBounds(140, 70, 200, 25);
        add(authorField);

        JLabel genreLabel = new JLabel("Genre:");
        genreLabel.setBounds(30, 110, 100, 25);
        add(genreLabel);

        String[] genres = {"Fiction", "Non-Fiction", "Mystery", "Science Fiction", "Fantasy", "Others"};
        genreComboBox = new JComboBox<>(genres);
        genreComboBox.setBounds(140, 110, 200, 25);
        add(genreComboBox);

        JLabel priceLabel = new JLabel("Price:");
        priceLabel.setBounds(30, 150, 100, 25);
        add(priceLabel);

        priceField = new JTextField();
        priceField.setBounds(140, 150, 200, 25);
        add(priceField);

        addButton = new JButton("Add");
        addButton.setBounds(140, 190, 80, 30);
        add(addButton);

        backButton = new JButton("Back");
        backButton.setBounds(30, 190, 80, 30);
        add(backButton);

        addButton.addActionListener(e -> {
            String title = titleField.getText().trim();
            String author = authorField.getText().trim();
            String genre = (String) genreComboBox.getSelectedItem();
            String priceText = priceField.getText().trim();

            if(title.isEmpty() || author.isEmpty() || priceText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields");
                return;
            }

            try {
                double price = Double.parseDouble(priceText);
                bookService.addBook(new Book(title, author, genre, price));
                JOptionPane.showMessageDialog(this, "Book added successfully");
                // Clear fields
                titleField.setText("");
                authorField.setText("");
                priceField.setText("");
                genreComboBox.setSelectedIndex(0);
            } catch(NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid price value");
            }
        });

        backButton.addActionListener(e -> {
            dispose();           // Close AddBookFrame
            parent.setVisible(true);  // Show ManageBooksFrame again
        });
    }
}


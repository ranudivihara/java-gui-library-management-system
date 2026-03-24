package gui;

import service.BookService;
import model.Book;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class SearchBookFrame extends JFrame {
    private BookService bookService;
    private JFrame parent;

    private JComboBox<String> genreComboBox;
    private JTextArea resultsArea;
    private JButton searchButton, backButton;

    public SearchBookFrame(BookService bookService, JFrame parent) {
        this.bookService = bookService;
        this.parent = parent;

        setTitle("Search Books by Genre");
        setSize(500, 400);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel genreLabel = new JLabel("Select Genre:");
        genreLabel.setBounds(30, 30, 100, 25);
        add(genreLabel);

        String[] genres = {"Fiction", "Non-Fiction", "Mystery", "Science Fiction", "Fantasy", "Others"};
        genreComboBox = new JComboBox<>(genres);
        genreComboBox.setBounds(140, 30, 200, 25);
        add(genreComboBox);

        searchButton = new JButton("Search");
        searchButton.setBounds(360, 30, 80, 25);
        add(searchButton);

        resultsArea = new JTextArea();
        resultsArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultsArea);
        scrollPane.setBounds(30, 70, 410, 250);
        add(scrollPane);

        backButton = new JButton("Back");
        backButton.setBounds(30, 330, 80, 25);
        add(backButton);

        searchButton.addActionListener(e -> {
            String genre = (String) genreComboBox.getSelectedItem();
            List<Book> foundBooks = bookService.searchBooksByGenre(genre);

            StringBuilder sb = new StringBuilder();
            for(Book b : foundBooks) {
                sb.append(String.format("Title: %s\nAuthor: %s\nPrice: $%.2f\n\n",
                    b.getTitle(), b.getAuthor(), b.getPrice()));
            }
            if (foundBooks.isEmpty()) {
                resultsArea.setText("No books found for genre: " + genre);
            } else {
                resultsArea.setText(sb.toString());
            }
        });

        backButton.addActionListener(e -> {
            dispose();
            parent.setVisible(true);
        });
    }
}

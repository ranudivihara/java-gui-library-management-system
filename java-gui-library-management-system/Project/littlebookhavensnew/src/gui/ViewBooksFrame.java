package gui;

import service.BookService;
import model.Book;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ViewBooksFrame extends JFrame {
    private BookService bookService;
    private JFrame parent;
    private JTextArea textArea;
    private JButton backButton;

    public ViewBooksFrame(BookService bookService, JFrame parent) {
        this.bookService = bookService;
        this.parent = parent;

        setTitle("View All Books");
        setSize(500, 400);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        textArea = new JTextArea();
        textArea.setEditable(false);
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        backButton = new JButton("Back");
        add(backButton, BorderLayout.SOUTH);

        backButton.addActionListener(e -> {
            dispose();
            parent.setVisible(true);
        });

        loadBooks();
    }

    private void loadBooks() {
        List<Book> books = bookService.getAllBooks();
        StringBuilder sb = new StringBuilder();
        for (Book b : books) {
            sb.append(String.format("Title: %s\nAuthor: %s\nGenre: %s\nPrice: $%.2f\n\n", 
                b.getTitle(), b.getAuthor(), b.getGenre(), b.getPrice()));
        }
        textArea.setText(sb.toString());
    }
}

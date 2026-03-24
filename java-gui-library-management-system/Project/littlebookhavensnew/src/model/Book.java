package model;

public class Book {
    
    private String title;
    private String author;
    private String genre;
    private double price;

    public Book(String title, String author, String genre, double price) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.price = price;
    }

    // Getters
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getGenre() { return genre; }
    public double getPrice() { return price; }

    // Optional: toString() for debug/logging
    @Override
    public String toString() {
        return title + " by " + author + " - " + genre + " - $" + price;
    }
}

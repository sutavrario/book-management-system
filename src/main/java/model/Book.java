package model;

/*
Book Entity
Represents table BOOKS
*/

public class Book {

    private int bookId;
    private String title;
    private String author;
    private double price;
    private String category;

    public Book() {}

    public Book(int bookId,
                String title,
                String author,
                double price,
                String category) {

        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        this.category = category;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    @Override
    public String toString() {

        return """
                -----------------------------------
                ID : %d
                Title : %s
                Author : %s
                Price : %.2f
                Category : %s
                -----------------------------------
                """
                .formatted(
                        bookId,
                        title,
                        author,
                        price,
                        category
                );
    }
}
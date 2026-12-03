
/*
 * Project: Virtual Library
 * Author: Astrid Kalenga
 * Date: December 1, 2026
 * Description: Stores book details, identifiers,
 * category, and availability.
 */

package virtuallibrary;

public class Book {
    private String bookId;
    private String title;
    private String author;
    private String category;
    private boolean available;

    // Creates a book with default values.
    public Book() {
        bookId = "";
        title = "";
        author = "";
        category = "";
        available = true;
    }

    // Creates a book with the given information.
    public Book(String bookId, String title, String author,
                String category, boolean available) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.available = available;
    }

    // Returns the book identifier.
    public String getBookId() {
        return bookId;
    }

    // Sets the book identifier.
    public void setBookId(String bookId) {
        this.bookId = bookId;
    }

    // Returns the book title.
    public String getTitle() {
        return title;
    }

    // Sets the book title.
    public void setTitle(String title) {
        this.title = title;
    }

    // Returns the book author.
    public String getAuthor() {
        return author;
    }

    // Sets the book author.
    public void setAuthor(String author) {
        this.author = author;
    }

    // Returns the book category.
    public String getCategory() {
        return category;
    }

    // Sets the book category.
    public void setCategory(String category) {
        this.category = category;
    }

    // Returns the availability of the book.
    public boolean isAvailable() {
        return available;
    }

    // Sets the availability of the book.
    public void setAvailable(boolean available) {
        this.available = available;
    }
}


// Project: Virtual Library
// Author: Brionna Morris
// Date: December 2, 2026
// Description: Store account details and the user's borrowed books.

package virtuallibrary;

import java.util.ArrayList;
import java.util.List;


public class LibraryUser {
    private String userId;
    private String username;
    private String password;
    private String email;
    private List<String> borrowedBooks;

//Creates a LibraryUser account with a userId, username, password, email, and a list of borrowed books.
    public LibraryUser(String userId, String username, String password, String email) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.email = email;
        this.borrowedBooks = new ArrayList<>();
    }

//Adds a book to the user's borrowed books list.
    public void borrowBook (String bookTitle) {
        borrowedBooks.add(bookTitle);
    }

//Removes a book from the user's borrowed books list when it's returned.
    public void returnBook(String bookTitle){
        borrowedBooks.remove(bookTitle);
    }

//Returns the user's ID.
    public String getUserId() {
        return userId;
    }

//Returns the username.
    public String getUsername() {
        return username;
    }

//Returns the user's email address
    public String getEmail() {
        return email;
    }

//Returns the list of borrowed books.
    public List<String> getBorrowedBooks() {
        return borrowedBooks;
    }

//Sets the user ID.
    public void setUserId(String userId){
        this.userId = userId;
    }

//Sets the username.
    public void setUsername(String username) {
        this.username = username;
    }

//Sets the user's email address.
    public void setEmail(String email) {
        this.email = email;
    }

//Sets the user's password.
     public void setPassword(String password) {
        this.password = password;
     }

//Returns user's account information and borrowed books list.
    public String toString() {
        return "User ID: " + userId +
                "\nUsername: " + username +
                "\nEmail: " + email +
                "\nBorrowed Books: " + borrowedBooks;          
    }

}

// Project: Virtual Library
// Author: Mubarak Russell
// Date: November 29, 2026
// Description: Stores basic library information and collection identifiers.

package virtuallibrary;

import java.util.ArrayList;

public class Library {
    private String libraryName;
    private ArrayList<String> bookIdentifiers;
    private ArrayList<String> userIdentifiers;
    private int maximumLoans;

    // Creates a library with a default name, empty collections, and a five-book limit.
    public Library() {
        libraryName = "Virtual Library";
        bookIdentifiers = new ArrayList<String>();
        userIdentifiers = new ArrayList<String>();
        maximumLoans = 5;
    }

    // Creates a library with a specified name and maximum loan limit.
    public Library(String name, int loanLimit) {
        libraryName = name;
        bookIdentifiers = new ArrayList<String>();
        userIdentifiers = new ArrayList<String>();
        maximumLoans = loanLimit;
    }

    // Returns the name of the library.
    public String getLibraryName() {
        return libraryName;
    }

    // Changes the name of the library.
    public void setLibraryName(String name) {
        libraryName = name;
    }

    // Returns the collection of book identifiers.
    public ArrayList<String> getBookIdentifiers() {
        return bookIdentifiers;
    }

    // Replaces the collection of book identifiers.
    public void setBookIdentifiers(ArrayList<String> identifiers) {
        bookIdentifiers = identifiers;
    }

    // Returns the collection of registered user identifiers.
    public ArrayList<String> getUserIdentifiers() {
        return userIdentifiers;
    }

    // Replaces the collection of registered user identifiers.
    public void setUserIdentifiers(ArrayList<String> identifiers) {
        userIdentifiers = identifiers;
    }

    // Returns the maximum number of books one user may borrow.
    public int getMaximumLoans() {
        return maximumLoans;
    }

    // Changes the maximum number of books one user may borrow.
    public void setMaximumLoans(int loanLimit) {
        maximumLoans = loanLimit;
    }
}

//80. Start with a base class Libraryltem that includes common attributes like itemID, title,
// and author, and methods like checkout() and returnltem().
// Create subclasses such as Book, Magazine, and DVD, each inheriting from Libraryltem.
// Add unique attributes to each subclass, like ISBN for Book, issueNumber for Magazine, and duration for DVD.

package com.library;

public class LibraryItem {
    private String itemID;
    private String title;
    private String author;

    private void checkout(){
        System.out.println("Checkout");
    }
    private void returnItem(){
        System.out.println("Item returned");
    }

}

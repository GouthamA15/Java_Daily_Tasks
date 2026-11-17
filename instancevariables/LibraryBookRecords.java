package com.Java_Daily_Tasks.instancevariables;

/*
A library keeps records of books. Each book has a title and author, but all books belong to the same library. Your task:
1. Define a class Book with: A static variable libraryName (shared by all books). Two instance variables title and A method author (unique for each book). displayInfo() to print book details.
2. In main() , update the library name before creating book objects.
 */

public class LibraryBookRecords {
    static String Library = "City Public Library";
    String title;
    String author;

    public void setDetails(String title, String author) {
        this.title = title;
        this.author = author;
    }
    

    public void displayInfo() {
        System.out.println("Library: "+Library);
        System.out.println("Title: "+title);
        System.out.println("Author: "+author);
    }

    static void main() {
        Library = "";
        LibraryBookRecords l1 = new LibraryBookRecords();
        LibraryBookRecords l2 = new LibraryBookRecords();
        l1.setDetails("The Great Gatsby", "F. Scott Fitzgerald");
        l1.displayInfo();
        System.out.println("====================================");
        l2.setDetails("1984", "George Orwell");
        l2.displayInfo();


    }
}

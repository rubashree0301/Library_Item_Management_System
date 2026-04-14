package com.library.model;

public class Book extends LibraryItem {
    private int pages;
    private String genre;

    public Book(int id, String title, String author, int pages, String genre) {
        super(id, title, author);
        this.pages = pages;
        this.genre = genre;
    }

    public void displayDetails() {
        super.displayDetails();
        System.out.println("Pages: " + pages);
        System.out.println("Genre: " + genre);
        System.out.println("Type: Book");
        System.out.println("----------------");
    }
}
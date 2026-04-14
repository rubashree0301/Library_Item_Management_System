package com.library.model;

public class DVD extends LibraryItem {
    private double duration;
    private String category;

    public DVD(int id, String title, String author, double duration, String category) {
        super(id, title, author);
        this.duration = duration;
        this.category = category;
    }

    public void displayDetails() {
        super.displayDetails();
        System.out.println("Duration: " + duration);
        System.out.println("Category: " + category);
        System.out.println("Type: DVD");
        System.out.println("----------------");
    }
}
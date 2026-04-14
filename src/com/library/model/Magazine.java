package com.library.model;

public class Magazine extends LibraryItem {
    private int issueNumber;
    private String month;

    public Magazine(int id, String title, String author, int issue, String month) {
        super(id, title, author);
        this.issueNumber = issue;
        this.month = month;
    }

    public void displayDetails() {
        super.displayDetails();
        System.out.println("Issue: " + issueNumber);
        System.out.println("Month: " + month);
        System.out.println("Type: Magazine");
        System.out.println("----------------");
    }
}
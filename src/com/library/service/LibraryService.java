package com.library.service;

import java.util.*;
import com.library.model.LibraryItem;

public class LibraryService {

    private List<LibraryItem> items = new ArrayList<>();

    // Add item
    public void addItem(LibraryItem item) {
        items.add(item);
        System.out.println("Item added!");
    }

    // Display all
    public void displayAll() {
        if (items.isEmpty()) {
            System.out.println("No items available");
            return;
        }
        for (LibraryItem item : items) {
            item.displayDetails();
        }
    }

    // Search by ID
    public void searchById(int id) {
        for (LibraryItem item : items) {
            if (item.getItemId() == id) {
                item.displayDetails();
                return;
            }
        }
        System.out.println("Item not found!");
    }

    // Remove item
    public void removeItem(int id) {
        Iterator<LibraryItem> it = items.iterator();
        while (it.hasNext()) {
            if (it.next().getItemId() == id) {
                it.remove();
                System.out.println("Item removed!");
                return;
            }
        }
        System.out.println("Item not found!");
    }
}
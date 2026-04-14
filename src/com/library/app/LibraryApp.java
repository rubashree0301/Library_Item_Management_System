package com.library.app;

import java.util.Scanner;
import com.library.model.*;
import com.library.service.LibraryService;

public class LibraryApp {

    public static void main(String[] args) {

        LibraryService service = new LibraryService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1.Add Book");
            System.out.println("2.Add Magazine");
            System.out.println("3.Add DVD");
            System.out.println("4.Display All");
            System.out.println("5.Search by ID");
            System.out.println("6.Delete Item");
            System.out.println("7.Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Enter id title author pages genre:");
                    service.addItem(new Book(
                        sc.nextInt(), sc.next(), sc.next(), sc.nextInt(), sc.next()
                    ));
                    break;

                case 2:
                    System.out.println("Enter id title author issue month:");
                    service.addItem(new Magazine(
                        sc.nextInt(), sc.next(), sc.next(), sc.nextInt(), sc.next()
                    ));
                    break;

                case 3:
                    System.out.println("Enter id title author duration category:");
                    service.addItem(new DVD(
                        sc.nextInt(), sc.next(), sc.next(), sc.nextDouble(), sc.next()
                    ));
                    break;

                case 4:
                    service.displayAll();
                    break;

                case 5:
                    System.out.println("Enter ID:");
                    service.searchById(sc.nextInt());
                    break;

                case 6:
                    System.out.println("Enter ID:");
                    service.removeItem(sc.nextInt());
                    break;

                case 7:
                    System.out.println("Exit...");
                    return;
            }
        }
    }
}
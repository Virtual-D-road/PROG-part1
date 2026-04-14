package com.mycompany.login.part1;

import java.util.HashMap;
import java.util.Scanner;

class User {
    String firstName;
    String lastName;
    String username;
    String password;
    String cellNumber;

    User(String firstName, String lastName, String username, String password, String cellNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.cellNumber = cellNumber;
    }
}

public class Login page {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HashMap<String, User> users = new HashMap<>();
        boolean running = true;

        while (running) {
            System.out.println("\n=== Login page ===");
            System.out.println("1. Login");
            System.out.println("2. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            if (choice == 1) {
                System.out.print("Enter username: ");
                String username = scanner.nextLine();

                System.out.print("Enter password: ");
                String password = scanner.nextLine();

                if (users.containsKey(username)) {
                    User user = users.get(username);
                    boolean passwordMatch = user.password.equals(password);

                    if (passwordMatch) {
                        System.out.println("Login successful! Welcome " + user.firstName + " " + user.lastName);
                    } else {
                        System.out.println("Login failed: Incorrect password.");
                    }
                } else {
                    System.out.println("No account found. Please register.");
                    // Registration "second page"
                    System.out.print("Enter first name: ");
                    String firstName = scanner.nextLine();

                    System.out.print("Enter last name: ");
                    String lastName = scanner.nextLine();

                    System.out.print("Choose a username: ");
                    String newUsername = scanner.nextLine();

                    System.out.print("Choose a password: ");
                    String newPassword = scanner.nextLine();

                    System.out.print("Enter cell number: ");
                    String cellNumber = scanner.nextLine();

                    User newUser = new User(firstName, lastName, newUsername, newPassword, cellNumber);
                    users.put(newUsername, newUser);

                    System.out.println("Registration successful! You can now log in.");
                }
            } else if (choice == 2) {
                running = false;
                System.out.println("Goodbye!");
            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }
        scanner.close();
    }
}
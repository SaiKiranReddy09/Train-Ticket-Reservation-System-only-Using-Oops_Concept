package com.TrainTicket;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final UserService userService = new UserService();
    private static final BookingService bookingService = new BookingService();

    public static void main(String[] args) {
        System.out.println("Welcome to Ticket Reservation (Console Demo)");
        userService.seedDemoUser(); // optional demo user: username=demo, password=demo123

        boolean running = true;
        while (running) {
            if (userService.getCurrentUser() == null) {
                showUnauthMenu();
                int choice = readInt();
                switch (choice) {
                    case 1 -> handleRegister();
                    case 2 -> handleLogin();
                    case 0 -> running = false;
                    default -> System.out.println("Invalid choice.");
                }
            } else {
                showAuthMenu();
                int choice = readInt();
                switch (choice) {
                    case 1 -> viewTrainsAndBook();
                    case 2 -> viewMyBookings();
                    case 3 -> cancelBooking();
                    case 4 -> updateProfile();
                    case 5 -> {
                        userService.logout();
                        System.out.println("Logged out.");
                    }
                    case 0 -> running = false;
                    default -> System.out.println("Invalid choice.");
                }
            }
        }

        System.out.println("Goodbye!");
    }

    private static void showUnauthMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("0. Exit");
        System.out.print("Choose: ");
    }

    private static void showAuthMenu() {
        System.out.println("\n--- USER MENU (Logged in as: " + userService.getCurrentUser().getName() + ") ---");
        System.out.println("1. View Trains & Book");
        System.out.println("2. View My Bookings");
        System.out.println("3. Cancel Booking");
        System.out.println("4. Update Profile");
        System.out.println("5. Logout");
        System.out.println("0. Exit");
        System.out.print("Choose: ");
    }

    private static void handleRegister() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine().trim();
        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();
        System.out.print("Enter email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Enter phone: ");
        String phone = scanner.nextLine().trim();

        boolean ok = userService.register(username, password, email, phone);
        if (ok) System.out.println("Registration successful! You can now login.");
        else System.out.println("Username already taken. Try another username.");
    }

    private static void handleLogin() {
        System.out.print("Username: ");
        String username = scanner.nextLine().trim();
        System.out.print("Password: ");
        String password = scanner.nextLine().trim();

        if (userService.login(username, password)) {
            System.out.println("Login successful. Welcome " + userService.getCurrentUser().getName() + "!");
        } else {
            System.out.println("Invalid credentials.");
        }
    }

    private static void viewTrainsAndBook() {
        List<Train> trains = bookingService.listtrains();
        System.out.println("\nAvailable Trains:");
        for (Train t : trains) {
            System.out.println(t);
        }
        System.out.print("Enter train id to book (or 0 to cancel): ");
        int tid = readInt();
        if (tid == 0) return;
        Booking b = bookingService.createbooking(userService.getCurrentUser().getId(), tid);
        if (b == null) System.out.println("Train id invalid.");
        else System.out.println("Booking created: " + b);
    }

    private static void viewMyBookings() {
        int uid = userService.getCurrentUser().getId();
        List<Booking> my = bookingService.getbookingsForuser(uid);
        System.out.println("\nYour Bookings:");
        if (my.isEmpty()) {
            System.out.println("No bookings found.");
        } else {
            my.forEach(System.out::println);
        }
    }

    private static void cancelBooking() {
        viewMyBookings();
        System.out.print("Enter booking id to cancel (or 0 to return): ");
        int bid = readInt();
        if (bid == 0) return;
        boolean ok = bookingService.cancelBooking(userService.getCurrentUser().getId(), bid);
        if (ok) System.out.println("Booking cancelled.");
        else System.out.println("Could not cancel booking (id invalid or already cancelled).");
    }

    private static void updateProfile() {
        User u = userService.getCurrentUser();
        System.out.println("Current details: " + u);
        System.out.print("New email (leave blank to keep): ");
        String email = scanner.nextLine().trim();
        System.out.print("New phone (leave blank to keep): ");
        String phone = scanner.nextLine().trim();
        System.out.print("New password (leave blank to keep): ");
        String pwd = scanner.nextLine().trim();

        boolean ok = userService.updateProfile(u.getId(),
                email.isBlank() ? null : email,
                phone.isBlank() ? null : phone,
                pwd.isBlank() ? null : pwd);

        if (ok) System.out.println("Profile updated.");
        else System.out.println("Update failed.");
    }

    private static int readInt() {
        try {
            String line = scanner.nextLine().trim();
            return Integer.parseInt(line);
        } catch (Exception e) {
            return -1;
        }
    }
}

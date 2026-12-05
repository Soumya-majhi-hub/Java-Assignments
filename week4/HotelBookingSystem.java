
import java.util.ArrayList;
import java.util.Scanner;

class Booking {
    int bookingId;
    String customerName;
    String roomType;
    int days;
    double pricePerDay;
    double totalCost;

    Booking(int bookingId, String customerName,
            String roomType, int days, double pricePerDay) {

        this.bookingId = bookingId;
        this.customerName = customerName;
        this.roomType = roomType;
        this.days = days;
        this.pricePerDay = pricePerDay;

        this.totalCost = days * pricePerDay;
    }

    void displayBooking() {
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Room Type: " + roomType);
        System.out.println("Number of Days: " + days);
        System.out.println("Price Per Day: Rs." + pricePerDay);
        System.out.println("Total Cost: Rs." + totalCost);
        System.out.println("-----------------------------");
    }
}

public class HotelBookingSystem {

    static ArrayList<Booking> bookings = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // Add Booking
    static void addBooking() {

        try {
            System.out.print("Enter Booking ID: ");
            int id = Integer.parseInt(sc.nextLine());

            for (Booking b : bookings) {
                if (b.bookingId == id) {
                    System.out.println("Booking ID already exists!");
                    return;
                }
            }

            System.out.print("Enter Customer Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Room Type (Single/Double/Luxury): ");
            String room = sc.nextLine();

            System.out.print("Enter Number of Days: ");
            int days = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Price Per Day: ");
            double price = Double.parseDouble(sc.nextLine());

            if (id <= 0 || days <= 0 || price <= 0 ||
                name.trim().isEmpty() || room.trim().isEmpty()) {
                System.out.println("Invalid booking details!");
                return;
            }

            Booking b = new Booking(id, name, room, days, price);

            bookings.add(b);

            System.out.println("Booking added successfully!");
            System.out.println("Total Cost: Rs." + b.totalCost);

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numeric values!");
        }
    }

    // Display Bookings
    static void displayBookings() {

        if (bookings.isEmpty()) {
            System.out.println("No bookings available!");
            return;
        }

        System.out.println("\n===== ALL BOOKINGS =====");

        for (Booking b : bookings) {
            b.displayBooking();
        }
    }

    // Cancel Booking
    static void cancelBooking() {

        System.out.print("Enter Booking ID to cancel: ");
        int id;

        try {
            id = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid Booking ID!");
            return;
        }

        for (Booking b : bookings) {
            if (b.bookingId == id) {
                bookings.remove(b);
                System.out.println("Booking cancelled successfully!");
                return;
            }
        }

        System.out.println("Booking ID not found!");
    }

    // Calculate Total Revenue
    static void calculateTotalCost() {

        double total = 0;

        for (Booking b : bookings) {
            total += b.totalCost;
        }

        System.out.println("Total Booking Cost: Rs." + total);
    }

    // Main Method
    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== HOTEL BOOKING MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Booking");
            System.out.println("2. Display Bookings");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Calculate Total Cost");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        addBooking();
                        break;

                    case 2:
                        displayBookings();
                        break;

                    case 3:
                        cancelBooking();
                        break;

                    case 4:
                        calculateTotalCost();
                        break;

                    case 5:
                        System.out.println("Thank you for using Hotel Booking System!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid menu choice!");
            }
        }
    }
}

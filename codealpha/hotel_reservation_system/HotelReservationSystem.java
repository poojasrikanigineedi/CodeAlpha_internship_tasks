import java.io.*;
import java.util.*;

class Room {
    private int roomNumber;
    private String roomType;
    private double price;
    private boolean available;

    public Room(int roomNumber, String roomType, double price) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.price = price;
        this.available = true;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void displayRoom() {
        System.out.println("Room No: " + roomNumber +
                " | Type: " + roomType +
                " | Price: Rs." + price +
                " | Available: " + available);
    }
}

class Reservation {
    private String customerName;
    private int roomNumber;

    public Reservation(String customerName, int roomNumber) {
        this.customerName = customerName;
        this.roomNumber = roomNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    @Override
    public String toString() {
        return customerName + "," + roomNumber;
    }
}

public class HotelReservationSystem {

    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Reservation> reservations = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        initializeRooms();
        loadBookings();

        int choice;

        do {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Booking Details");
            System.out.println("5. Make Payment");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewAvailableRooms();
                    break;
                case 2:
                    bookRoom();
                    break;
                case 3:
                    cancelReservation();
                    break;
                case 4:
                    viewBookings();
                    break;
                case 5:
                    makePayment();
                    break;
                case 6:
                    saveBookings();
                    System.out.println("Thank you for using the system.");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    public static void initializeRooms() {

        rooms.add(new Room(101, "Standard", 1000));
        rooms.add(new Room(102, "Standard", 1000));

        rooms.add(new Room(201, "Deluxe", 2000));
        rooms.add(new Room(202, "Deluxe", 2000));

        rooms.add(new Room(301, "Suite", 3500));
        rooms.add(new Room(302, "Suite", 3500));
    }

    public static void viewAvailableRooms() {

        System.out.println("\nAvailable Rooms:");

        for (Room room : rooms) {
            if (room.isAvailable()) {
                room.displayRoom();
            }
        }
    }

    public static void bookRoom() {

        System.out.print("Enter Customer Name: ");
        sc.nextLine();
        String name = sc.nextLine();

        viewAvailableRooms();

        System.out.print("Enter Room Number: ");
        int roomNo = sc.nextInt();

        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNo && room.isAvailable()) {

                room.setAvailable(false);

                reservations.add(new Reservation(name, roomNo));

                saveBookings();

                System.out.println("Room Booked Successfully!");
                return;
            }
        }

        System.out.println("Room not available.");
    }

    public static void cancelReservation() {

        System.out.print("Enter Room Number to Cancel: ");
        int roomNo = sc.nextInt();

        Reservation found = null;

        for (Reservation r : reservations) {
            if (r.getRoomNumber() == roomNo) {
                found = r;
                break;
            }
        }

        if (found != null) {

            reservations.remove(found);

            for (Room room : rooms) {
                if (room.getRoomNumber() == roomNo) {
                    room.setAvailable(true);
                }
            }

            saveBookings();

            System.out.println("Reservation Cancelled.");
        } else {
            System.out.println("Reservation not found.");
        }
    }

    public static void viewBookings() {

        if (reservations.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        System.out.println("\nBooking Details:");

        for (Reservation r : reservations) {
            System.out.println("Customer: " +
                    r.getCustomerName() +
                    " | Room No: " +
                    r.getRoomNumber());
        }
    }

    public static void makePayment() {

        System.out.print("Enter Room Number: ");
        int roomNo = sc.nextInt();

        for (Room room : rooms) {

            if (room.getRoomNumber() == roomNo) {

                System.out.println("Amount to Pay: Rs." + room.getPrice());

                System.out.print("Confirm Payment? (Y/N): ");
                char ch = sc.next().charAt(0);

                if (ch == 'Y' || ch == 'y') {
                    System.out.println("Payment Successful!");
                } else {
                    System.out.println("Payment Cancelled.");
                }

                return;
            }
        }

        System.out.println("Room not found.");
    }

    public static void saveBookings() {

        try {

            BufferedWriter writer =
                    new BufferedWriter(new FileWriter("bookings.txt"));

            for (Reservation r : reservations) {
                writer.write(r.toString());
                writer.newLine();
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving bookings.");
        }
    }

    public static void loadBookings() {

        try {

            File file = new File("bookings.txt");

            if (!file.exists()) {
                return;
            }

            BufferedReader reader =
                    new BufferedReader(new FileReader(file));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                String name = data[0];
                int roomNo = Integer.parseInt(data[1]);

                reservations.add(new Reservation(name, roomNo));

                for (Room room : rooms) {
                    if (room.getRoomNumber() == roomNo) {
                        room.setAvailable(false);
                    }
                }
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("Error loading bookings.");
        }
    }
}
package HotelManagementSystem;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
public class Hotel {
    Room[] rooms;
    Reservation[] reservations;
    int reservationCount;
    int nextBookingId;
    Hotel() {
        rooms = new Room[6];
        reservations = new Reservation[20];
        reservationCount = 0;
        nextBookingId = 1001;
        rooms[0] = new Room(101, "Standard", 1000);
        rooms[1] = new Room(102, "Standard", 1000);
        rooms[2] = new Room(201, "Deluxe", 2000);
        rooms[3] = new Room(202, "Deluxe", 2000);
        rooms[4] = new Room(301, "Suite", 3500);
        rooms[5] = new Room(302, "Suite", 3500);
        loadBookings();
    }
    void viewRooms() {
        System.out.println("\n===== HOTEL ROOMS =====");
        for (int i = 0; i < rooms.length; i++) {
            System.out.println("Room: " + rooms[i].roomNumber
                    + " | Category: " + rooms[i].category
                    + " | Price: Rs." + rooms[i].price
                    + " | Available: " + rooms[i].available);
        }
    }
    void searchRooms(String category) {
        System.out.println("\n===== SEARCH RESULTS =====");
        boolean found = false;
        for (int i = 0; i < rooms.length; i++) {
            if (rooms[i].category.equalsIgnoreCase(category)
                    && rooms[i].available) {
                System.out.println("Room: " + rooms[i].roomNumber
                        + " | Category: " + rooms[i].category
                        + " | Price: Rs." + rooms[i].price);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No available rooms found.");
        }
    }
    void bookRoom(int roomNumber, String customerName) {
        for (int i = 0; i < rooms.length; i++) {
            if (rooms[i].roomNumber == roomNumber) {
                if (rooms[i].available) {
                    if (reservationCount < reservations.length) {
                        Reservation reservation = new Reservation(
                                nextBookingId,
                                customerName,
                                rooms[i].roomNumber,
                                rooms[i].category,
                                rooms[i].price
                        );
                        reservations[reservationCount] = reservation;
                        reservationCount++;
                        nextBookingId++;
                        rooms[i].available = false;
                        System.out.println("Room booked successfully!");
                        System.out.println("Booking ID: " + reservation.bookingId);
                        System.out.println("Room Number: " + reservation.roomNumber);
                        System.out.println("Category: " + reservation.category);
                        System.out.println("Amount: Rs." + reservation.amount);
                        saveBooking(reservation);
                    } else {
                        System.out.println("Reservation limit reached.");
                    }

                } else {
                    System.out.println("Room is already booked.");
                }
                return;
            }
        }
        System.out.println("Room not found.");
    }
    void saveBooking(Reservation reservation) {
        try {
            FileWriter fw = new FileWriter("bookings.txt", true);
            fw.write("Booking ID: " + reservation.bookingId + "\n");
            fw.write("Customer Name: " + reservation.customerName + "\n");
            fw.write("Room Number: " + reservation.roomNumber + "\n");
            fw.write("Category: " + reservation.category + "\n");
            fw.write("Amount: Rs." + reservation.amount + "\n");
            fw.write("Payment Status: "
                    + (reservation.paid ? "Paid" : "Not Paid") + "\n");
            fw.write("-----------------------------\n");
            fw.close();
            System.out.println("Booking saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving booking.");
        }
    }
    void loadBookings() {
        try {
            FileReader fr = new FileReader("bookings.txt");
            BufferedReader br = new BufferedReader(fr);
            String line;
            int bookingId = 0;
            String customerName = "";
            int roomNumber = 0;
            String category = "";
            double amount = 0;
            boolean paid = false;
            while ((line = br.readLine()) != null) {
                if (line.startsWith("Booking ID: ")) {
                    bookingId = Integer.parseInt(
                            line.substring(12)
                    );
                }
                else if (line.startsWith("Customer Name: ")) {
                    customerName = line.substring(15);
                }
                else if (line.startsWith("Room Number: ")) {
                    roomNumber = Integer.parseInt(
                            line.substring(13)
                    );
                }
                else if (line.startsWith("Category: ")) {
                    category = line.substring(10);
                }
                else if (line.startsWith("Amount: Rs.")) {
                    amount = Double.parseDouble(
                            line.substring(11)
                    );
                }
                else if (line.startsWith("Payment Status: ")) {
                    String status = line.substring(16);
                    if (status.equals("Paid")) {
                        paid = true;
                    } else {
                        paid = false;
                    }
                }
                else if (line.startsWith("----------------")) {
                    if (reservationCount < reservations.length
                            && bookingId != 0) {
                        Reservation reservation = new Reservation(
                                bookingId,
                                customerName,
                                roomNumber,
                                category,
                                amount
                        );
                        reservation.paid = paid;
                        reservations[reservationCount] = reservation;
                        reservationCount++;
                        if (bookingId >= nextBookingId) {
                            nextBookingId = bookingId + 1;
                        }
                        for (int i = 0; i < rooms.length; i++) {
                            if (rooms[i].roomNumber == roomNumber) {
                                rooms[i].available = false;
                            }
                        }
                    }
                    bookingId = 0;
                    customerName = "";
                    roomNumber = 0;
                    category = "";
                    amount = 0;
                    paid = false;
                }
            }
            br.close();
        } catch (IOException e) {
            // File will be created when first booking is made.
        }
    }
    void cancelReservation(int bookingId) {
        for (int i = 0; i < reservationCount; i++) {
            if (reservations[i].bookingId == bookingId) {
                int roomNumber = reservations[i].roomNumber;
                for (int j = 0; j < rooms.length; j++) {
                    if (rooms[j].roomNumber == roomNumber) {
                        rooms[j].available = true;
                    }
                }
                reservations[i] = reservations[reservationCount - 1];
                reservations[reservationCount - 1] = null;
                reservationCount--;
                System.out.println("Reservation cancelled successfully!");
                return;
            }
        }
        System.out.println("Booking ID not found.");
    }
    void viewBooking(int bookingId) {
        for (int i = 0; i < reservationCount; i++) {
            if (reservations[i].bookingId == bookingId) {
                System.out.println("\n===== BOOKING DETAILS =====");
                System.out.println("Booking ID: "
                        + reservations[i].bookingId);
                System.out.println("Customer Name: "
                        + reservations[i].customerName);
                System.out.println("Room Number: "
                        + reservations[i].roomNumber);
                System.out.println("Category: "
                        + reservations[i].category);
                System.out.println("Amount: Rs."
                        + reservations[i].amount);
                System.out.println("Payment Status: "
                        + (reservations[i].paid ? "Paid" : "Not Paid"));
                return;
            }
        }
        System.out.println("Booking ID not found.");
    }
    void makePayment(int bookingId) {
        for (int i = 0; i < reservationCount; i++) {
            if (reservations[i].bookingId == bookingId) {
                if (reservations[i].paid) {
                    System.out.println("Payment already completed.");
                } else {
                    System.out.println("\n===== PAYMENT =====");
                    System.out.println("Amount: Rs."
                            + reservations[i].amount);
                    System.out.println("Payment successful!");
                    reservations[i].paid = true;
                    updateFile();
                }
                return;
            }
        }
        System.out.println("Booking ID not found.");
    }
    void updateFile() {
        try {
            FileWriter fw = new FileWriter("bookings.txt");
            for (int i = 0; i < reservationCount; i++) {
                Reservation reservation = reservations[i];
                fw.write("Booking ID: " + reservation.bookingId + "\n");
                fw.write("Customer Name: " + reservation.customerName + "\n");
                fw.write("Room Number: " + reservation.roomNumber + "\n");
                fw.write("Category: " + reservation.category + "\n");
                fw.write("Amount: Rs." + reservation.amount + "\n");
                fw.write("Payment Status: "
                        + (reservation.paid ? "Paid" : "Not Paid") + "\n");
                fw.write("-----------------------------\n");
            }
            fw.close();
        } catch (IOException e) {
            System.out.println("Error updating file.");
        }
    }
}
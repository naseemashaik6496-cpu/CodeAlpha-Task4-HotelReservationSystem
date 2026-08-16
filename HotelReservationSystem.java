package HotelManagementSystem;
import java.util.Scanner;
public class HotelReservationSystem {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Hotel hotel=new Hotel();
		int choice;
		do {
			System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
			System.out.println("1. View Rooms");
			System.out.println("2. Search Rooms");
			System.out.println("3. Book Room");
			System.out.println("4. Cancel Reservation");
			System.out.println("5. View Booking");
			System.out.println("6. Make Payment");
			System.out.println("7. Exit");
			System.out.print("Enter your choice: ");
			choice=sc.nextInt();
			if(choice==1) {
				hotel.viewRooms();
			}
			else if(choice==2) {
				System.out.println("\n===== SEARCH ROOMS =====");
				System.out.println("1. Standard");
				System.out.println("2. Deluxe");
				System.out.println("3. Suite");
				System.out.print("Enter category: ");
				int categoryChoice=sc.nextInt();
				String category="";
				if(categoryChoice==1)
					category="Standard";
				else if(categoryChoice==2)
					category="Deluxe";
				else if(categoryChoice==3)
					category="Suite";
				else
					System.out.println("Invalid category.");
				if(!category.equals(""))
					hotel.searchRooms(category);
			}
			else if(choice==3) {
				System.out.println("\n===== BOOK ROOM =====");
				System.out.print("Enter your name: ");
				sc.nextLine();
				String customerName=sc.nextLine();
				System.out.print("Enter room number: ");
				int roomNumber=sc.nextInt();
				hotel.bookRoom(roomNumber,customerName);
			}
			else if(choice==4) {
				System.out.println("\n===== CANCEL RESERVATION =====");
				System.out.print("Enter booking ID: ");
				int bookingId=sc.nextInt();
				hotel.cancelReservation(bookingId);
			}
			else if(choice==5) {
				System.out.println("\n===== VIEW BOOKING =====");
				System.out.print("Enter booking ID: ");
				int bookingId=sc.nextInt();
				hotel.viewBooking(bookingId);
			}
			else if(choice==6) {
				System.out.println("\n===== MAKE PAYMENT =====");
				System.out.print("Enter booking ID: ");
				int bookingId=sc.nextInt();
				hotel.makePayment(bookingId);
			}
			else if(choice==7) {
				System.out.println("\nThank you for using Hotel Reservation System!");
			}
			else {
				System.out.println("Invalid choice.");
			}
		} while(choice!=7);
		sc.close();
	}
}
package HotelManagementSystem;
public class Reservation {
	int bookingId;
	String customerName;
	int roomNumber;
	String category;
	double amount;
	boolean paid;
	Reservation(int bookingId,String customerName,int roomNumber,String category,double amount) {
		this.bookingId=bookingId;
		this.customerName=customerName;
		this.roomNumber=roomNumber;
		this.category=category;
		this.amount=amount;
		this.paid=false;
}
}

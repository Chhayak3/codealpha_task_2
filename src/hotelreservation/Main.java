package hotelreservation;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
        Hotel hotel = new Hotel();
        PaymentService paymentService = new PaymentService();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Book Room\n2. Cancel Booking\n3. View Bookings\n4. Exit");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter your name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter room category (Standard/Deluxe/Suite): ");
                    String category = scanner.nextLine();
                    Booking booking = hotel.bookRoom(name, category);
                    if (booking != null) {
                        boolean paid = paymentService.simulatePayment(booking.getBookingId());
                        booking.setPaid(paid);
                        System.out.println("Booking successful! ID: " + booking.getBookingId());
                    } else {
                        System.out.println("No available rooms in that category.");
                    }
                    break;
                case 2:
                    System.out.print("Enter booking ID to cancel: ");
                    String id = scanner.nextLine();
                    boolean cancelled = hotel.cancelBooking(id);
                    System.out.println(cancelled ? "Booking cancelled." : "Booking ID not found.");
                    break;
                case 3:
                    FileManager.viewBookings();
                    break;
                case 4:
                    System.exit(0);
            }
        }
    }

}

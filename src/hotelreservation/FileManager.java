package hotelreservation;
import java.io.*;
import java.util.*;
public class FileManager {

	private static final String FILE_PATH = "bookings.txt";
	
    public static void saveBooking(Booking booking) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            writer.write(booking.getBookingId() + "," + booking.getCustomerName() + "," +
                         booking.getRoom().getRoomId() + "," + booking.getRoom().getCategory() + "," +
                         booking.isPaid());
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void viewBookings() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            System.out.println("Booking Details:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


}

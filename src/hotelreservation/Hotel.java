package hotelreservation;
import java.util.*;
public class Hotel {
	  private List<Room> rooms = new ArrayList<>();
	    private List<Booking> bookings = new ArrayList<>();

	    public Hotel() {
	        rooms.add(new Room("101", "Standard"));
	        rooms.add(new Room("102", "Deluxe"));
	        rooms.add(new Room("103", "Suite"));
	    }

	    public Room searchAvailableRoom(String category) {
	        for (Room room : rooms) {
	            if (room.getCategory().equalsIgnoreCase(category) && room.isAvailable()) {
	                return room;
	            }
	        }
	        return null;
	    }

	    public Booking bookRoom(String customerName, String category) {
	        Room room = searchAvailableRoom(category);
	        if (room != null) {
	            room.setAvailable(false);
	            Booking booking = new Booking(UUID.randomUUID().toString(), customerName, room);
	            bookings.add(booking);
	            FileManager.saveBooking(booking);
	            return booking;
	        }
	        return null;
	    }

	    public boolean cancelBooking(String bookingId) {
	        for (Booking booking : bookings) {
	            if (booking.getBookingId().equals(bookingId)) {
	                booking.getRoom().setAvailable(true);
	                bookings.remove(booking);
	                return true;
	            }
	        }
	        return false;
	    }
}

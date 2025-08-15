package hotelreservation;

public class Booking {

	 private String bookingId;
	    private String customerName;
	    private Room room;
	    private boolean isPaid;

	    public Booking(String bookingId, String customerName, Room room) {
	        this.bookingId = bookingId;
	        this.customerName = customerName;
	        this.room = room;
	        this.isPaid = false;
	    }

		public String getBookingId() {
			return bookingId;
		}

		public void setBookingId(String bookingId) {
			this.bookingId = bookingId;
		}

		public String getCustomerName() {
			return customerName;
		}

		public void setCustomerName(String customerName) {
			this.customerName = customerName;
		}

		public Room getRoom() {
			return room;
		}

		public void setRoom(Room room) {
			this.room = room;
		}

		public boolean isPaid() {
			return isPaid;
		}

		public void setPaid(boolean isPaid) {
			this.isPaid = isPaid;
		}
}

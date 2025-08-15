package hotelreservation;

public class Room {
	private String roomId;
    private String category;
    private boolean isAvailable;

    public Room(String roomId, String category) {
        this.roomId = roomId;
        this.category = category;
        this.isAvailable = true;
    }

	public String getRoomId() {
		return roomId;
	}

	public void setRoomId(String roomId) {
		this.roomId = roomId;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public boolean isAvailable() {
		return isAvailable;
	}

	public void setAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}
}

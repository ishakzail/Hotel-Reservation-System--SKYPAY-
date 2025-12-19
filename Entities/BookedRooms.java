package Entities;

import java.util.Date;

public class BookedRooms {
	
	 private Date checkIn;
	 private Date checkOut;
	 private Rooms room;
	 private Users user;	
	 private Long TotalPrice;
	 private Long Duration;
	 
	 // Store snapshot of room info at booking time (so setRoom doesn't affect past bookings)
	 private int roomPriceAtBooking;
	 private String roomTypeAtBooking;
	 private float userBalanceAtBooking;
	 
	 public BookedRooms(Date checkIn, Date checkOut, Rooms room, Users user) throws Exception{
		 
		 if(checkOut.before(checkIn) || checkIn.equals(checkOut)) {
			 throw new Exception("User " + user.getId() + " cannot book Room " + room.getRoomNumber() + 
					 ": Invalid dates (check-out must be after check-in)");
		 } else {
			 this.room = room;
			 this.checkIn = checkIn;
			 this.checkOut = checkOut;
			 this.user = user;
			 
			 // Store snapshot of room and user info at booking time
			 this.roomPriceAtBooking = room.getPrice();
			 this.roomTypeAtBooking = room.getRoomType().getRoomTypeName();
			 this.userBalanceAtBooking = user.getBalance();
		 }
	 }
	 
	 public Date getCheckIn() {
		 return this.checkIn;
	 }
	 
	 public Date getCheckOut() {
		 return this.checkOut;
	 }
	 
	 public Rooms getRoom() {
		 return this.room;
	 }
	 
	 public Users getUser() {
		 return this.user;
	 }
	 
	 public Long getTotalPrice() {
		return TotalPrice;
	}

	 public void setTotalPrice(Long totalPrice) {
		 TotalPrice = totalPrice;
	 }

	public Long getDuration() {
		 return Duration;
	}

	public void setDuration(Long duration) {
		 Duration = duration;
	}
	
	public int getRoomPriceAtBooking() {
		return roomPriceAtBooking;
	}
	
	public String getRoomTypeAtBooking() {
		return roomTypeAtBooking;
	}
	
	public float getUserBalanceAtBooking() {
		return userBalanceAtBooking;
	}
}

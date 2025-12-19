package Entities;
import java.util.Date;

import Enums.RoomType;

public class Rooms {
	
	private int roomNumber;
	private RoomType roomType;
	private int price;

	public int getRoomNumber() {
		return roomNumber;
	}
	public void setRoomNumber(int roomNumber) {
		this.roomNumber = roomNumber;
	}
		
	public RoomType getRoomType() {
		return roomType;
	}
	public void setRoomType(RoomType roomType) {
		this.roomType = roomType;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	
	
	@Override
	public boolean equals(Object o ){
		if (o==null) return false;
		if(!(o instanceof Rooms)) return false;
		Rooms room = (Rooms) o;
		if ( this.roomNumber != room.roomNumber) return false;
		return true;
	}


	
	
	 
}

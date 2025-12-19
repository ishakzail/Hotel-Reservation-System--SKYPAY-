package Services;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import Entities.BookedRooms;
import Entities.Rooms;
import Entities.Users;
import Enums.RoomType;

public class Service {
	ArrayList<Rooms> rooms = new ArrayList<>();
	ArrayList<Users> users = new ArrayList<>();
	ArrayList<BookedRooms> bookRooms = new ArrayList<>();

	BookRoomService bookRoomService = new BookRoomService();
	
	void bookRoom(int userId, int roomNumber, Date checkIn, Date checkOut) {
		
		Users foundUser = null;
		Rooms foundRoom = null;
		
		// Find the user
		for(Users user : users) {
			if(user.getId() == userId) {
				foundUser = user;
				break;
			}
		}
		
		// Find the room
		for(Rooms room : rooms) {
			if(room.getRoomNumber() == roomNumber) {
				foundRoom = room;
				break;
			}
		}
		
		// Validate user and room exist
		if(foundUser == null) {
			System.out.println("Booking FAILED: User " + userId + " does not exist.");
			return;
		}
		
		if(foundRoom == null) {
			System.out.println("Booking FAILED: Room " + roomNumber + " does not exist.");
			return;
		}
		
		bookRoomService.BookRoom(bookRooms, users, foundUser, foundRoom, checkIn, checkOut);
	}
	
	void setUser(int userId, int balance) {
		Users user = new Users();
		user.setId(userId);
		user.setBalance(balance);
		
		// If user doesn't exist, create user
		if(!users.contains(user)) {
			users.add(user);
		} else {
			// If already exists, update the balance of user
			int index = 0;
			for(Users userRecord : users) {
				if(userRecord.getId() == userId) {
					userRecord.setBalance(balance);
					users.set(index, userRecord);
					break;
				}
				index++;
			}
		}
	}
	
	void setRoom(int roomNumber, RoomType roomType, int roomPricePerNight) {
		
		Rooms room = new Rooms();
		room.setPrice(roomPricePerNight);
		room.setRoomNumber(roomNumber);
		room.setRoomType(roomType);
		
		// Check if rooms list contains room (by room number)
		if(!rooms.contains(room)) {
			// Find number of rooms with the same room type
			long nbrOfRoomsWithSameType = rooms.stream()
					.filter(roomRes -> roomRes.getRoomType() == roomType).count();
			
			// If no room with the same room type, create the room
			if(nbrOfRoomsWithSameType == 0) {
				rooms.add(room);
			}
			
			// If there is a room with the same room type 
			if(nbrOfRoomsWithSameType == 1) {
				// Check if the existing room has different price per night
				boolean isValid = rooms.stream().anyMatch(
						roomRecord ->
							roomRecord.getRoomType() == roomType
							&& roomRecord.getPrice() != roomPricePerNight							
						);
				if(isValid) {
					rooms.add(room);
				}
			}
		} else {

			// Note: This updates the Rooms object, but BookedRooms stores a snapshot
			// of the price at booking time, so previous bookings are NOT impacted
			int index = 0;
			for(Rooms roomRecord : rooms) {
				if(roomRecord.getRoomNumber() == roomNumber) {
					roomRecord.setPrice(roomPricePerNight);
					roomRecord.setRoomType(roomType);
					rooms.set(index, roomRecord);
					break;
				}
				index++;
			}
		}
	}
	
	// Print all rooms and bookings from LATEST to OLDEST
	void printAll() {
		System.out.println("RoomNumber \tRoomType \tPrice \tCheckIn \tCheckOut \tUser \tTotal Price");
		System.out.println("-------------------------------------------------------------------------------");
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

		// Iterate from last to first 
		for(int i = rooms.size() - 1; i >= 0; i--) {
			Rooms room = rooms.get(i);
			
			// Find bookings for this room
			for(int j = bookRooms.size() - 1; j >= 0; j--) {
				BookedRooms bookroom = bookRooms.get(j);
				
				if(room.equals(bookroom.getRoom())) {
					int roomNumber = room.getRoomNumber();
					// Use the room type at BOOKING TIME
					String roomType = bookroom.getRoomTypeAtBooking();
					// Use the price at BOOKING TIME
					int price = bookroom.getRoomPriceAtBooking();
					String checkIn = sdf.format(bookroom.getCheckIn());
					String checkOut = sdf.format(bookroom.getCheckOut());
					int userId = bookroom.getUser().getId();
					long totalPrice = bookroom.getTotalPrice();
					
					System.out.println(roomNumber + " \t\t" + roomType + " \t" + price + " \t" + 
							checkIn + " \t" + checkOut + " \t" + userId + " \t" + totalPrice);
				}
			}
		}
	}
	
	Date convertStringToDate(String date) throws ParseException {
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		return sdf.parse(date);
	}
	
	// Print all users from LATEST to OLDEST
	void printAllUsers() {
		System.out.println("UserId \tUser Balance");
		System.out.println("------------------------");
		
		// Iterate from last to first
		for(int i = users.size() - 1; i >= 0; i--) {
			Users user = users.get(i);
			System.out.println(user.getId() + " \t" + user.getBalance());
		}
	}
}

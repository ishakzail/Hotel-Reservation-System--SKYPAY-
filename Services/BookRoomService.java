package Services;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

import Entities.BookedRooms;
import Entities.Rooms;
import Entities.Users;
import Interfaces.BookRoomInterface;

public class BookRoomService implements BookRoomInterface {

	@Override
	public void BookRoom(ArrayList<BookedRooms> bookedRoomsList, List<Users> usersList, Users user, Rooms room, Date checkIn, Date checkOut) {
		
		// Before processing the booking, check if the room is available
		if(!verifyIfRoomAvailable(bookedRoomsList, room, checkIn, checkOut)) {
			System.out.println("Booking FAILED: Room " + room.getRoomNumber() + " is not available for the requested period.");
			return;
		}
		
		try {
			BookedRooms bookedRooms = new BookedRooms(checkIn, checkOut, room, user);
			long duration = calculDuration(checkIn, checkOut);				
			long totalPrice = totalPrice(duration, room.getPrice());
			
			// Check if user balance is sufficient
			if(user.getBalance() >= totalPrice) {
				bookedRooms.setDuration(duration);
				bookedRooms.setTotalPrice(totalPrice);
				
				// Add the booked room to booking list
				bookedRoomsList.add(bookedRooms);
				
				// Update user balance
				user = updateUserBalance(user, totalPrice);
				
				// Update user in the list
				int index = 0;
				for(Users userRes : usersList) {
					if(userRes.getId() == user.getId()) {
						usersList.set(index, user);
						break;
					}
					index++;
				}
				
				System.out.println("Booking SUCCESS: User " + user.getId() + " booked Room " + room.getRoomNumber() + 
						" for " + duration + " night(s). Total: " + totalPrice + ". New balance: " + user.getBalance());
				
			} else {
				System.out.println("Booking FAILED: User " + user.getId() + " has insufficient balance. " +
						"Required: " + totalPrice + ", Available: " + user.getBalance());
			}
			
		} catch (Exception e) {
			System.out.println("Booking FAILED: " + e.getMessage());
		}
	}
	
	@Override
	public boolean verifyIfRoomAvailable(List<BookedRooms> bookedRoomsList, Rooms room, Date checkIn, Date checkOut) {
		
		for(BookedRooms booking : bookedRoomsList) {
			if(booking.getRoom().equals(room)) {
				// Two date ranges overlap if: start1 < end2 AND start2 < end1
				// This correctly handles all overlap scenarios
				boolean overlaps = checkIn.before(booking.getCheckOut()) && booking.getCheckIn().before(checkOut);
				
				if(overlaps) {
					return false;
				}
			}
		}
		
		return true;
	}
	
	// Calculate how many nights for a booking
	@Override
	public long calculDuration(Date checkIn, Date checkOut) {
	    long diffMillis = checkOut.getTime() - checkIn.getTime();
	    return TimeUnit.DAYS.convert(diffMillis, TimeUnit.MILLISECONDS);
	}
	
	// Calculate the total price for a booking operation
	@Override
	public long totalPrice(long duration, int price) {
		return duration * price;
	}

	// Update user balance after booking
	@Override
	public Users updateUserBalance(Users user, long totalPrice) {
		user.setBalance(user.getBalance() - totalPrice);
		return user;
	}
}

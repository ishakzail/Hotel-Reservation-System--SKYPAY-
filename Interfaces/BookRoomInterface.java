package Interfaces;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import Entities.BookedRooms;
import Entities.Rooms;
import Entities.Users;



public interface BookRoomInterface {

	public void  BookRoom(ArrayList<BookedRooms>  bookedRoomsList,List<Users> UsersList,  Users user, Rooms room, Date checkIn, Date checkOut);
	public long calculDuration(Date checkIn, Date checkOut);
	public long totalPrice(long duration,int price);
	public boolean verifyIfRoomAvailable(List<BookedRooms> bookedRoomsList,Rooms room,Date checkIn, Date checkOut);
	public Users updateUserBalance(Users user,long totalPrice);
	
	
	
}

import java.text.ParseException;
import Enums.RoomType;
import Services.Service;

public class Main {

    public static void main(String[] args) {
        Service service = new Service();
        
        System.out.println("=== SETTING UP ROOMS ===");

        service.setRoom(1, RoomType.Standard_Suite, 1000);
        service.setRoom(2, RoomType.Junior_Suite, 2000);
        service.setRoom(3, RoomType.Master_Suite, 3000);
        
        System.out.println("\n=== SETTING UP USERS ===");

        service.setUser(1, 5000);
        service.setUser(2, 10000);
        
        System.out.println("\n=== PROCESSING BOOKINGS ===");
        try {
            // User 1 tries booking Room 2 from 30/06/2026 to 07/07/2026 (7 nights)
            service.bookRoom(1, 2, service.convertStringToDate("30/06/2026"), service.convertStringToDate("07/07/2026"));
            
            // User 1 tries booking Room 2 from 07/07/2026 to 30/06/2026 (invalid dates)
            service.bookRoom(1, 2, service.convertStringToDate("07/07/2026"), service.convertStringToDate("30/06/2026"));
            
            // User 1 tries booking Room 1 from 07/07/2026 to 08/07/2026 (1 night)
            service.bookRoom(1, 1, service.convertStringToDate("07/07/2026"), service.convertStringToDate("08/07/2026"));
            
            // User 2 tries booking Room 1 from 07/07/2026 to 09/07/2026 (2 nights)
            service.bookRoom(2, 1, service.convertStringToDate("07/07/2026"), service.convertStringToDate("09/07/2026"));
            
            // User 2 tries booking Room 3 from 07/07/2026 to 08/07/2026 (1 night)
            service.bookRoom(2, 3, service.convertStringToDate("07/07/2026"), service.convertStringToDate("08/07/2026"));
            
        } catch (ParseException e) {
            e.printStackTrace();
        }
        
        System.out.println("\n=== UPDATING ROOM 1 PRICE ===");
        service.setRoom(1, RoomType.Master_Suite, 10000);
        System.out.println("Room 1 price updated to 10000 (should not affect previous bookings)");
        
        System.out.println("\n=== ALL BOOKINGS (Latest to Oldest) ===");
        service.printAll();
        
        System.out.println("\n=== ALL USERS (Latest to Oldest) ===");
        service.printAllUsers();
    }
}

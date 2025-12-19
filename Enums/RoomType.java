package Enums;

public enum RoomType {
	  	
		Standard_Suite("standard suite"),
	    Junior_Suite("junior suite"),
	    Master_Suite("master suite");
	    
	    private final String roomTypeName;

	    RoomType(String roomTypeName) {
	        this.roomTypeName = roomTypeName;
	    }

	    public String getRoomTypeName() {
	        return roomTypeName;
	    }
	    
}

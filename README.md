# Hotel Reservation System

A simplified Hotel Reservation System (for SkyPay Test 2) implemented in Java that manages rooms, users, and bookings.

## 📁 Project Structure

```
├── Main.java                          # Entry point with test cases
├── Entities/
│   ├── Users.java                     # User entity (id, balance)
│   ├── Rooms.java                     # Room entity (roomNumber, type, price)
│   └── BookedRooms.java               # Booking entity with snapshot data
├── Enums/
│   └── RoomType.java                  # Room types enumeration
├── Interfaces/
│   └── BookRoomInterface.java         # Booking service contract
└── Services/
    ├── Service.java                   # Main service with all operations
    └── BookRoomService.java           # Booking logic implementation
```

## 🏨 Entities

### User
- **id**: Unique identifier
- **balance**: Available funds for bookings

### Room
- **roomNumber**: Unique room identifier
- **roomType**: Type of room (Standard Suite, Junior Suite, Master Suite)
- **price**: Price per night

### BookedRooms (Booking)
- **checkIn / checkOut**: Booking period
- **room / user**: References to booked room and user
- **duration**: Number of nights
- **totalPrice**: Total cost of the booking
- **Snapshot data**: Stores room price and type at booking time (so future price changes don't affect past bookings)

## 🔧 Room Types

| Type | Enum Value |
|------|------------|
| Standard Suite | `RoomType.Standard_Suite` |
| Junior Suite | `RoomType.Junior_Suite` |
| Master Suite | `RoomType.Master_Suite` |

## 📋 Service Methods

### `setUser(int userId, int balance)`
Creates a new user or updates an existing user's balance.

### `setRoom(int roomNumber, RoomType roomType, int roomPricePerNight)`
Creates a new room or updates an existing room's price. **Important**: Updating a room's price does NOT affect previous bookings.

### `bookRoom(int userId, int roomNumber, Date checkIn, Date checkOut)`
Attempts to book a room for a user. The booking will succeed only if:
1. The user exists
2. The room exists
3. The dates are valid (checkOut must be after checkIn)
4. The room is available for the requested period
5. The user has sufficient balance

### `printAll()`
Prints all rooms and their bookings from latest to oldest, showing the room info **at the time of booking**.

### `printAllUsers()`
Prints all users and their current balances from latest to oldest.

## 🔄 Booking Flow

```
┌─────────────────────────────────────────────────────────────┐
│                    bookRoom() Called                         │
└─────────────────────────────────────────────────────────────┘
                              │
                              ▼
                    ┌─────────────────┐
                    │  User exists?   │──No──▶ FAIL: User not found
                    └─────────────────┘
                              │ Yes
                              ▼
                    ┌─────────────────┐
                    │  Room exists?   │──No──▶ FAIL: Room not found
                    └─────────────────┘
                              │ Yes
                              ▼
                    ┌─────────────────┐
                    │  Valid dates?   │──No──▶ FAIL: Invalid dates
                    │ (checkOut > checkIn)
                    └─────────────────┘
                              │ Yes
                              ▼
                    ┌─────────────────┐
                    │ Room available? │──No──▶ FAIL: Room occupied
                    └─────────────────┘
                              │ Yes
                              ▼
                    ┌─────────────────┐
                    │ Enough balance? │──No──▶ FAIL: Insufficient funds
                    │ (balance >= totalPrice)
                    └─────────────────┘
                              │ Yes
                              ▼
              ┌───────────────────────────────┐
              │        BOOKING SUCCESS        │
              │  • Create booking record      │
              │  • Store snapshot data        │
              │  • Deduct from user balance   │
              └───────────────────────────────┘
```

## 🧮 Price Calculation

```
Total Price = Number of Nights × Room Price per Night

Number of Nights = (CheckOut Date - CheckIn Date) in days
```

## ⚡ Room Availability Check

Two booking periods overlap if:
```
newCheckIn < existingCheckOut AND existingCheckIn < newCheckOut
```

If there's any overlap with an existing booking for the same room, the new booking is rejected.

## 🧪 Test Case

The `Main.java` includes a complete test scenario:

1. **Setup Rooms**:
   - Room 1: Standard Suite, 1000/night
   - Room 2: Junior Suite, 2000/night
   - Room 3: Master Suite, 3000/night

2. **Setup Users**:
   - User 1: Balance 5000
   - User 2: Balance 10000

3. **Booking Attempts**:
   | # | User | Room | Period | Expected Result |
   |---|------|------|--------|-----------------|
   | 1 | 1 | 2 | 30/06 → 07/07 | ❌ FAIL (needs 14000, has 5000) |
   | 2 | 1 | 2 | 07/07 → 30/06 | ❌ FAIL (invalid dates) |
   | 3 | 1 | 1 | 07/07 → 08/07 | ✅ SUCCESS (1 night × 1000) |
   | 4 | 2 | 1 | 07/07 → 09/07 | ❌ FAIL (overlap with booking #3) |
   | 5 | 2 | 3 | 07/07 → 08/07 | ✅ SUCCESS (1 night × 3000) |

4. **Update Room**: `setRoom(1, Master_Suite, 10000)` - changes Room 1 price but doesn't affect booking #3

5. **Final Balances**:
   - User 1: 5000 - 1000 = **4000**
   - User 2: 10000 - 3000 = **7000**

## 🚀 How to Run

```bash
# Compile all files
javac -d out Enums/RoomType.java Entities/*.java Interfaces/*.java Services/*.java Main.java

# Run the application
java -cp out Main
```
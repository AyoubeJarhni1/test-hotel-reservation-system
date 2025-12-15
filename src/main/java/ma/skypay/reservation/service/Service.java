package ma.skypay.reservation.service;

import ma.skypay.reservation.enums.RoomType;
import ma.skypay.reservation.exception.*;
import ma.skypay.reservation.model.Booking;
import ma.skypay.reservation.model.Room;
import ma.skypay.reservation.model.Users;

import java.util.ArrayList;
import java.util.Date;

public class Service {

    ArrayList<Room> rooms;
    ArrayList<Users> users;
    ArrayList<Booking> bookings;

    public Service() {
        this.rooms = new ArrayList<>();
        this.users = new ArrayList<>();
        this.bookings = new ArrayList<>();
    }


    public void setRoom(int roomNumber, RoomType roomType, int roomPricePerNight){
        Room existingRoom = rooms.stream()
                .filter(r -> r.getRoomNumber() == roomNumber).findFirst()
                .orElse(null);
       validateRoomPrice(roomPricePerNight);
        if (existingRoom == null) {
            rooms.add(new Room(roomNumber, roomPricePerNight, roomType));
        } else {
            existingRoom.setRoomType(roomType);
            existingRoom.setPricePerNight(roomPricePerNight);
        }
    }

    boolean isDuplicatedRoom(int roomNumber){
        for(Room room : rooms){
            if(room.getRoomNumber() == roomNumber){
                throw new RoomAlreadyExistException("A room with this number already exists.");
            }
        }
        return false;
    }

    void validateRoomPrice(int roomPricePerNight){
        for(Room room : rooms){
            if (room.getPricePerNight()== roomPricePerNight) {
                throw new RoomWithSamePriceAlreadyExistException("A room with the same price per night already exists.");
            }
        }
    }


    public void bookRoom(int userId, int roomNumber, Date checkIn, Date checkOut){
             validateDate(checkIn, checkOut);
             Users user= users.stream().filter(u -> u.getId() == userId).findFirst().orElseThrow(() -> new UserNotFoundException("User not found."));
             Room room= rooms.stream().filter(r -> r.getRoomNumber() == roomNumber).findFirst().orElseThrow(() -> new RoomNotFoundException("Room not found."));
            checkAvailability(roomNumber, checkIn, checkOut);
            int nights = (int) ((checkOut.getTime() - checkIn.getTime()) / (1000 * 60 * 60 * 24));
            checkUserBalance(user, room ,nights);
            user.updateBalance(room.getPricePerNight() * nights);
        Room roomSnapshot = new Room(room.getRoomNumber(), room.getPricePerNight(), room.getRoomType());
            bookings.add(new Booking(bookings.size() + 1, user, roomSnapshot, nights, checkIn, checkOut));
    }


    public void printAll() {
        System.out.println("Rooms:");
        for (int i = rooms.size() - 1; i >= 0; i--) {
            System.out.println(rooms.get(i));
        }
        System.out.println("\nBookings:");
        for (int i = bookings.size() - 1; i >= 0; i--) {
            System.out.println(bookings.get(i));
        }
    }

    public void setUser(int userId, int balance){
        for (Users user : users) {
            if (user.getId() == userId) {
                throw new UserAlreadyExistException("A user with this ID already exists.");
            }
        }
        Users user = new Users(userId, balance);
        users.add(user);
    }

    public void printAllUsers(){
        for(int i=users.size()-1; i>=0; i--){
            Users user = users.get(i);
            System.out.println("User ID: " + user.getId() + ", Balance: " + user.getBalance());
        }
    }


    void checkUserBalance( Users user, Room room, int nights){
        int totalPrice = room.getPricePerNight() * nights;
        if(user.getBalance() < totalPrice){
            throw new InsufficientBalanceException("User has insufficient balance for this booking.");
        }
    }

    void checkAvailability(int roomNumber, Date checkIn, Date checkOut){
        validateDate(checkIn, checkOut);
        Room room= rooms.stream().filter(r -> r.getRoomNumber() == roomNumber).findFirst().orElseThrow(() -> new RoomNotFoundException("Room not found."));
        for(Booking booking : bookings){
            if(booking.getRoom().getRoomNumber() == roomNumber){
                if((checkIn.before(booking.getCheckOutDate()) && checkOut.after(booking.getCheckInDate()))){
                    throw new RoomNotAvailableException("Room is not available for the selected dates.");
                }
            }
        }
    }

    void validateDate(Date checkIn, Date checkOut){
        if (checkIn.after(checkOut) || checkIn.equals(checkOut)) {
            throw new InvalidDateException("Check-in date must be before check-out date.");
        }
    }

}

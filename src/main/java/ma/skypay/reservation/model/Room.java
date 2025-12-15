package ma.skypay.reservation.model;

import ma.skypay.reservation.enums.RoomType;

public class Room {

    private final int roomNumber;
    private int pricePerNight;
    private RoomType roomType;

    public Room(int roomNumber, int pricePerNight, RoomType roomType) {
        this.roomNumber = roomNumber;
        this.pricePerNight = pricePerNight;
        this.roomType = roomType;
    }
    public int getRoomNumber() {
        return roomNumber;
    }
    public int getPricePerNight() {
        return pricePerNight;
    }
    public void setPricePerNight(int pricePerNight) {
        this.pricePerNight = pricePerNight;
    }
    public RoomType getRoomType() {
        return roomType;
    }
    public void setRoomType(RoomType roomType) {
        this.roomType = roomType;
    }

    @Override
    public String toString() {
        return "Room{" +
                "roomNumber=" + roomNumber +
                ", pricePerNight=" + pricePerNight +
                ", roomType=" + roomType +
                '}';
    }
}

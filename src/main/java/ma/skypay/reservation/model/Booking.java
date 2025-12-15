package ma.skypay.reservation.model;

import java.time.LocalDate;
import java.util.Date;

public class Booking {

    private final int bookingId;
    private final Users user;
    private final Room room;
    private final int nights;
    private final int totalPrice;
    private final Date checkInDate;
    private final Date checkOutDate;

    public Booking(int bookingId, Users user, Room room, int nights, Date checkInDate, Date checkOutDate) {
        this.bookingId = bookingId;
        this.user = user;
        this.room = room;
        this.nights = nights;
        this.totalPrice = room.getPricePerNight() * nights;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkInDate;
    }


    public Room getRoom() {
        return room;
    }

    public Date getCheckInDate() {
        return checkInDate;
    }

    public Date getCheckOutDate() {
        return checkOutDate;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "bookingId=" + bookingId +
                ", user=" + user +
                ", room=" + room +
                ", nights=" + nights +
                ", totalPrice=" + totalPrice +
                ", checkInDate=" + checkInDate +
                ", checkOutDate=" + checkOutDate +
                '}';
    }
}

package ma.skypay.reservation.exception;

public class RoomWithSamePriceAlreadyExistException extends RuntimeException {

    public RoomWithSamePriceAlreadyExistException(String message) {
        super(message);
    }

}

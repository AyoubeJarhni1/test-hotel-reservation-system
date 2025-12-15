package ma.skypay.reservation.exception;

public class RoomAlreadyExistException extends RuntimeException {

    public RoomAlreadyExistException(String message) {
        super(message);
    }

}

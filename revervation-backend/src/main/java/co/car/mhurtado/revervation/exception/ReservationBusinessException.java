package co.car.mhurtado.revervation.exception;

/**
 * Base exception for reservation business rule violations.
 */
public class ReservationBusinessException extends RuntimeException {

    public ReservationBusinessException(String message) {
        super(message);
    }
}

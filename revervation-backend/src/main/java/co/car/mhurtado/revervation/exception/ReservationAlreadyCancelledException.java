package co.car.mhurtado.revervation.exception;

/**
 * Thrown when attempting to cancel a reservation that is already cancelled.
 */
public class ReservationAlreadyCancelledException extends ReservationBusinessException {

    private final Long reservationId;

    public ReservationAlreadyCancelledException(Long reservationId) {
        super("Reservation with id %d is already cancelled".formatted(reservationId));
        this.reservationId = reservationId;
    }

    public Long getReservationId() {
        return reservationId;
    }
}

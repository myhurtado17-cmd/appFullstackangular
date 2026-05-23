package co.car.mhurtado.revervation.exception;

/**
 * Thrown when a reservation with the given identifier does not exist.
 */
public class ReservationNotFoundException extends ReservationBusinessException {

    private final Long reservationId;

    public ReservationNotFoundException(Long reservationId) {
        super("Reservation not found with id %d".formatted(reservationId));
        this.reservationId = reservationId;
    }

    public Long getReservationId() {
        return reservationId;
    }
}

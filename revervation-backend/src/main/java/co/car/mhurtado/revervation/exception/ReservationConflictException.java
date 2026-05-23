package co.car.mhurtado.revervation.exception;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Thrown when a reservation already exists for the requested date and time.
 */
public class ReservationConflictException extends ReservationBusinessException {

    private final LocalDate date;
    private final LocalTime time;

    public ReservationConflictException(LocalDate date, LocalTime time) {
        super("A reservation already exists for date %s and time %s".formatted(date, time));
        this.date = date;
        this.time = time;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getTime() {
        return time;
    }
}

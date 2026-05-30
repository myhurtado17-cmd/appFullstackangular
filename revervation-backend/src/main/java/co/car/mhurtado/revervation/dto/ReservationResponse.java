package co.car.mhurtado.revervation.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import co.car.mhurtado.revervation.entity.ReservationStatus;

/**
 * Reservation data returned by the API.
 */
public record ReservationResponse(
        Long id,
        String customerName,
        LocalDate date,
        LocalTime time,
        String service,
        ReservationStatus status
) {
}

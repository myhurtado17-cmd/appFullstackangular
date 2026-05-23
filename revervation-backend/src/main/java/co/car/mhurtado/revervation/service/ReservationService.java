package co.car.mhurtado.revervation.service;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import co.car.mhurtado.revervation.entity.ReservationEntity;
import co.car.mhurtado.revervation.entity.ReservationStatus;
import co.car.mhurtado.revervation.exception.ReservationAlreadyCancelledException;
import co.car.mhurtado.revervation.exception.ReservationConflictException;
import co.car.mhurtado.revervation.exception.ReservationNotFoundException;
import co.car.mhurtado.revervation.repository.ReservationRepository;

/**
 * Application service for reservation business operations.
 */
@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;

    public ReservationService(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    /**
     * Creates a reservation when no other active reservation exists for the same date and time.
     *
     * @param customerName name of the customer
     * @param date         reservation date
     * @param time         reservation time
     * @param service      requested service
     * @return the persisted reservation
     * @throws ReservationConflictException when an active reservation already occupies the slot
     */
    @Transactional
    public ReservationEntity createReservation(
            String customerName,
            LocalDate date,
            LocalTime time,
            String service) {
        if (reservationRepository.existsByDateAndTimeAndStatus(date, time, ReservationStatus.ACTIVE)) {
            throw new ReservationConflictException(date, time);
        }

        var reservation = new ReservationEntity();
        reservation.setCostumerName(customerName);
        reservation.setDate(date);
        reservation.setTime(time);
        reservation.setService(service);
        reservation.setStatus(ReservationStatus.ACTIVE);

        return reservationRepository.save(reservation);
    }

    /**
     * Cancels an existing reservation by its identifier.
     *
     * @param id reservation identifier
     * @return the cancelled reservation
     * @throws ReservationNotFoundException         when no reservation exists for the id
     * @throws ReservationAlreadyCancelledException when the reservation is already cancelled
     */
    @Transactional
    public ReservationEntity cancelReservation(Long id) {
        var reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new ReservationNotFoundException(id));

        if (reservation.getStatus() == ReservationStatus.CANCELLED) {
            throw new ReservationAlreadyCancelledException(id);
        }

        reservation.setStatus(ReservationStatus.CANCELLED);
        return reservationRepository.save(reservation);
    }
}

package co.car.mhurtado.revervation.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import co.car.mhurtado.revervation.dto.CreateReservationRequest;
import co.car.mhurtado.revervation.dto.ReservationResponse;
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
     * Returns every reservation stored in the database.
     *
     * @return all reservations as response DTOs
     */
    @Transactional(readOnly = true)
    public List<ReservationResponse> findAllReservations() {
        return reservationRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    /**
     * Creates a reservation when no other active reservation exists for the same
     * date and time.
     *
     * @param request validated reservation data
     * @return the created reservation as a response DTO
     * @throws ReservationConflictException when an active reservation already
     *                                      occupies the slot
     */
    @Transactional
    public ReservationResponse createReservation(CreateReservationRequest request) {
        if (reservationRepository.existsByDateAndTimeAndStatus(
                request.date(), request.time(), ReservationStatus.ACTIVE)) {
            throw new ReservationConflictException(request.date(), request.time());
        }

        var reservation = new ReservationEntity();
        reservation.setCostumerName(request.customerName());
        reservation.setDate(request.date());
        reservation.setTime(request.time());
        reservation.setService(request.service());
        reservation.setStatus(ReservationStatus.ACTIVE);

        return toResponse(reservationRepository.save(reservation));
    }

    /**
     * Cancels an existing reservation by its identifier.
     *
     * @param id reservation identifier
     * @throws ReservationNotFoundException         when no reservation exists for
     *                                              the id
     * @throws ReservationAlreadyCancelledException when the reservation is already
     *                                              cancelled
     */
    @Transactional
    public void cancelReservation(Long id) {
        var reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new ReservationNotFoundException(id));

        if (reservation.getStatus() == ReservationStatus.CANCELLED) {
            throw new ReservationAlreadyCancelledException(id);
        }

        reservation.setStatus(ReservationStatus.CANCELLED);
        reservationRepository.save(reservation);
    }

    private ReservationResponse toResponse(ReservationEntity entity) {
        return new ReservationResponse(
                entity.getId(),
                entity.getCostumerName(),
                entity.getDate(),
                entity.getTime(),
                entity.getService(),
                entity.getStatus());
    }
}

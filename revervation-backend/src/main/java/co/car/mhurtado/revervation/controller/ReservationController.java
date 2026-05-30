package co.car.mhurtado.revervation.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.car.mhurtado.revervation.dto.CreateReservationRequest;
import co.car.mhurtado.revervation.dto.ReservationResponse;
import co.car.mhurtado.revervation.service.ReservationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

/**
 * REST API for reservation management.
 */
@RestController
@RequestMapping("api/reservations")
@Tag(name = "Reservations controller", description = "Reservation management endpoints")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    /**
     * Returns every reservation in the system.
     *
     * @return all reservations with HTTP 200
     */
    @GetMapping
    @Operation(summary = "List all reservations")
    public ResponseEntity<List<ReservationResponse>> findAll() {
        return ResponseEntity.ok(reservationService.findAllReservations());
    }

    /**
     * Creates a new reservation when the requested slot is available.
     *
     * @param request validated reservation data
     * @return the created reservation with HTTP 201
     */
    @PostMapping
    @Operation(summary = "Create a new reservation")
    public ResponseEntity<ReservationResponse> create(@RequestBody @Valid CreateReservationRequest request) {
        var response = reservationService.createReservation(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Cancels an existing reservation by its identifier.
     *
     * @param id reservation identifier
     * @return empty response with HTTP 204
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Cancel a reservation by id")
    public ResponseEntity<Void> cancel(@PathVariable Long id) {
        reservationService.cancelReservation(id);
        return ResponseEntity.noContent().build();
    }
}

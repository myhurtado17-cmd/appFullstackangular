package co.car.mhurtado.revervation.repository;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.data.jpa.repository.JpaRepository;

import co.car.mhurtado.revervation.entity.ReservationEntity;
import co.car.mhurtado.revervation.entity.ReservationStatus;

public interface ReservationRepository extends JpaRepository<ReservationEntity, Long> {

    boolean existsByDateAndTime(LocalDate date, LocalTime time);

    boolean existsByDateAndTimeAndStatus(LocalDate date, LocalTime time, ReservationStatus status);
}

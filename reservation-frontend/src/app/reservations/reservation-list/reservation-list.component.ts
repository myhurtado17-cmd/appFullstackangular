import {
  ChangeDetectionStrategy,
  Component,
  inject,
  OnInit,
  signal,
} from '@angular/core';
import { RouterLink } from '@angular/router';
import {
  ReservationResponse,
  ReservationStatus,
} from '../../models/reservation.models';
import { ReservationService } from '../../service/reservatio.services';

@Component({
  selector: 'app-reservation-list',
  imports: [RouterLink],
  templateUrl: './reservation-list.component.html',
  styleUrl: './reservation-list.component.css',
  changeDetection: ChangeDetectionStrategy.OnPush,
})
export class ReservationListComponent implements OnInit {
  private readonly reservationService = inject(ReservationService);

  readonly reservations = signal<ReservationResponse[]>([]);
  readonly loading = signal(true);
  readonly error = signal<string | null>(null);
  readonly cancellingId = signal<number | null>(null);

  readonly ReservationStatus = ReservationStatus;

  ngOnInit(): void {
    this.loadReservations();
  }

  loadReservations(): void {
    this.loading.set(true);
    this.error.set(null);

    this.reservationService.getAllReservations().subscribe({
      next: (reservations) => {
        this.reservations.set(reservations);
        this.loading.set(false);
      },
      error: () => {
        this.error.set('No se pudieron cargar las reservas.');
        this.loading.set(false);
      },
    });
  }

  cancelReservation(reservation: ReservationResponse): void {
    if (reservation.status === ReservationStatus.CANCELLED) {
      return;
    }

    this.cancellingId.set(reservation.id);
    this.error.set(null);

    this.reservationService.cancelReservation(reservation.id).subscribe({
      next: () => {
        this.reservations.update((list) =>
          list.map((item) =>
            item.id === reservation.id
              ? { ...item, status: ReservationStatus.CANCELLED }
              : item,
          ),
        );
        this.cancellingId.set(null);
      },
      error: () => {
        this.error.set('No se pudo cancelar la reserva.');
        this.cancellingId.set(null);
      },
    });
  }

  isCancelling(id: number): boolean {
    return this.cancellingId() === id;
  }

  canCancel(reservation: ReservationResponse): boolean {
    return (
      reservation.status === ReservationStatus.ACTIVE &&
      !this.isCancelling(reservation.id)
    );
  }
}

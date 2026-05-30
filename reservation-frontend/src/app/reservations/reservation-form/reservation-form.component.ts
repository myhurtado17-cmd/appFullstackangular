import { HttpErrorResponse } from '@angular/common/http';
import {
  ChangeDetectionStrategy,
  Component,
  inject,
  signal,
} from '@angular/core';
import {
  NonNullableFormBuilder,
  ReactiveFormsModule,
  Validators,
} from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AVAILABLE_SERVICES } from '../constants/available-services';
import { ReservationService } from '../../service/reservatio.services';
import { ToastService } from '../../shared/toast/toast.service';
import { getProblemDetailMessage } from '../../shared/utils/problem-detail.util';

@Component({
  selector: 'app-reservation-form',
  imports: [ReactiveFormsModule, RouterLink],
  templateUrl: './reservation-form.component.html',
  styleUrl: './reservation-form.component.css',
  changeDetection: ChangeDetectionStrategy.OnPush,
})
export class ReservationFormComponent {
  private readonly fb = inject(NonNullableFormBuilder);
  private readonly reservationService = inject(ReservationService);
  private readonly toastService = inject(ToastService);
  private readonly router = inject(Router);

  readonly availableServices = AVAILABLE_SERVICES;
  readonly submitting = signal(false);

  readonly form = this.fb.group({
    nombreCliente: ['', Validators.required],
    fecha: ['', Validators.required],
    hora: ['', Validators.required],
    servicio: ['', Validators.required],
  });

  onSubmit(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }

    const { nombreCliente, fecha, hora, servicio } = this.form.getRawValue();

    this.submitting.set(true);

    this.reservationService
      .createReservation({
        customerName: nombreCliente,
        date: fecha,
        time: hora,
        service: servicio,
      })
      .subscribe({
        next: () => {
          this.submitting.set(false);
          this.router.navigate(['/reservations']);
        },
        error: (error: HttpErrorResponse) => {
          this.submitting.set(false);
          this.toastService.showError(
            getProblemDetailMessage(
              error,
              'No se pudo guardar la reserva. Inténtalo de nuevo.',
            ),
          );
        },
      });
  }

  isInvalid(controlName: keyof typeof this.form.controls): boolean {
    const control = this.form.controls[controlName];
    return control.invalid && control.touched;
  }
}

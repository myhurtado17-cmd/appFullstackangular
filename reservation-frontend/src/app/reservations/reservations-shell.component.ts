import { ChangeDetectionStrategy, Component, inject } from '@angular/core';
import { Router, RouterOutlet } from '@angular/router';
import { ReservationListComponent } from './reservation-list/reservation-list.component';

@Component({
  selector: 'app-reservations-shell',
  imports: [ReservationListComponent, RouterOutlet],
  template: `
    <app-reservation-list />

    <dialog
      #modal
      class="app-modal"
      (click)="onBackdropClick($event, modal)"
      (close)="onModalClosed()"
    >
      <div class="app-modal__panel" role="document">
        <router-outlet
          (activate)="openModal(modal)"
          (deactivate)="closeModal(modal)"
        />
      </div>
    </dialog>
  `,
  changeDetection: ChangeDetectionStrategy.OnPush,
})
export class ReservationsShellComponent {
  private readonly router = inject(Router);

  private closingFromRoute = false;

  openModal(modal: HTMLDialogElement): void {
    if (!modal.open) {
      modal.showModal();
    }
  }

  closeModal(modal: HTMLDialogElement): void {
    if (!modal.open) {
      return;
    }

    this.closingFromRoute = true;
    modal.close();
    queueMicrotask(() => {
      this.closingFromRoute = false;
    });
  }

  onBackdropClick(event: MouseEvent, modal: HTMLDialogElement): void {
    if (event.target === modal) {
      modal.close();
    }
  }

  onModalClosed(): void {
    if (this.closingFromRoute) {
      return;
    }

    // If the user closes the dialog (ESC/backdrop), return to the list.
    this.router.navigate(['/reservations'], { replaceUrl: true });
  }
}

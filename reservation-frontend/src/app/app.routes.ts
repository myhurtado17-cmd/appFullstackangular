import { Routes } from '@angular/router';

export const routes: Routes = [
  {
    path: '',
    redirectTo: 'reservations',
    pathMatch: 'full',
  },
  {
    path: 'reservations',
    loadComponent: () =>
      import('./reservations/reservations-shell.component').then(
        (m) => m.ReservationsShellComponent,
      ),
    children: [
      {
        path: 'new',
        loadComponent: () =>
          import('./reservations/reservation-form/reservation-form.component').then(
            (m) => m.ReservationFormComponent,
          ),
      },
    ],
  },
];

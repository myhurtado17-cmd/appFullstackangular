import { Injectable, signal } from '@angular/core';
import { ToastMessage, ToastType } from './toast.models';

@Injectable({ providedIn: 'root' })
export class ToastService {
  readonly toasts = signal<ToastMessage[]>([]);

  show(message: string, type: ToastType = 'info'): void {
    const toast: ToastMessage = {
      id: crypto.randomUUID(),
      message,
      type,
    };

    this.toasts.update((current) => [...current, toast]);

    setTimeout(() => this.dismiss(toast.id), 6000);
  }

  showError(message: string): void {
    this.show(message, 'error');
  }

  dismiss(id: string): void {
    this.toasts.update((current) => current.filter((toast) => toast.id !== id));
  }
}

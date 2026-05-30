import { HttpErrorResponse } from '@angular/common/http';

export function getProblemDetailMessage(
  error: HttpErrorResponse,
  fallback: string,
): string {
  const body = error.error;

  if (
    typeof body === 'object' &&
    body !== null &&
    'detail' in body &&
    typeof body.detail === 'string'
  ) {
    return body.detail;
  }

  return fallback;
}

import { HttpClient } from "@angular/common/http";
import { inject, Injectable } from "@angular/core";
import { Observable } from "rxjs";
import { CreateReservationRequest, ReservationResponse } from "../models/reservation.models";

@Injectable({ providedIn: 'root' })
export class ReservationService {

    private http = inject(HttpClient);
    baseUrl = 'http://localhost:8080/api/reservations';

    getAllReservations(): Observable<ReservationResponse[]> {
        return this.http.get<ReservationResponse[]>(this.baseUrl);
    }

    createReservation(request: CreateReservationRequest): Observable<ReservationResponse> {
        return this.http.post<ReservationResponse>(this.baseUrl, request);
    }

    cancelReservation(id: number): Observable<void> {
        return this.http.delete<void>(`${this.baseUrl}/${id}`);
    }
}
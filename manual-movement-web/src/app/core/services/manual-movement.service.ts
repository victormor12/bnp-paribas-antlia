import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';

import { CreateManualMovementRequest, ManualMovement } from '../models/manual-movement.model';

@Injectable({ providedIn: 'root' })
export class ManualMovementService {
  private readonly http = inject(HttpClient);
  private readonly manualMovementsUrl = '/api/manual-movements';

  getManualMovements(): Observable<ManualMovement[]> {
    return this.http.get<ManualMovement[]>(this.manualMovementsUrl);
  }

  createManualMovement(request: CreateManualMovementRequest): Observable<ManualMovement> {
    return this.http.post<ManualMovement>(this.manualMovementsUrl, request);
  }
}

import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { ManualMovementService } from './manual-movement.service';

describe('ManualMovementService', () => {
  let service: ManualMovementService;
  let httpTesting: HttpTestingController;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });

    service = TestBed.inject(ManualMovementService);
    httpTesting = TestBed.inject(HttpTestingController);
  });

  afterEach(() => httpTesting.verify());

  it('should list all manual movements', () => {
    const movements = [
      {
        month: 2,
        year: 2019,
        launchNumber: 1,
        productCode: 'P001',
        cosifCode: 'COSIF000001',
        description: 'Movimento manual',
        movementDate: '2026-07-17T18:30:00',
        username: 'TESTE',
        amount: 150.75,
      },
    ];

    service.getManualMovements().subscribe((response) => expect(response).toEqual(movements));

    const request = httpTesting.expectOne('/api/manual-movements');
    expect(request.request.method).toBe('GET');
    request.flush(movements);
  });

  it('should create a manual movement', () => {
    const payload = {
      month: 2,
      year: 2019,
      productCode: 'P001',
      cosifCode: 'COSIF000001',
      description: 'Movimento manual',
      amount: 150.75,
    };
    const createdMovement = {
      ...payload,
      launchNumber: 1,
      movementDate: '2026-07-17T18:30:00',
      username: 'TESTE',
    };

    service
      .createManualMovement(payload)
      .subscribe((response) => expect(response).toEqual(createdMovement));

    const request = httpTesting.expectOne('/api/manual-movements');
    expect(request.request.method).toBe('POST');
    expect(request.request.body).toEqual(payload);
    request.flush(createdMovement, { status: 201, statusText: 'Created' });
  });
});

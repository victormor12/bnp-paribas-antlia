import { ComponentFixture, TestBed } from '@angular/core/testing';
import { of } from 'rxjs';

import { ManualMovementService } from '../../core/services/manual-movement.service';
import { ProductCatalogService } from '../../core/services/product-catalog.service';
import { ManualMovementsPageComponent } from './manual-movements-page.component';

describe('ManualMovementsPageComponent', () => {
  let fixture: ComponentFixture<ManualMovementsPageComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ManualMovementsPageComponent],
      providers: [
        {
          provide: ProductCatalogService,
          useValue: {
            getProducts: vi.fn(() =>
              of([{ code: 'P001', description: 'Produto 001', status: 'A' }]),
            ),
            getProductCosifs: vi.fn(() => of([])),
          },
        },
        {
          provide: ManualMovementService,
          useValue: {
            getManualMovements: vi.fn(() =>
              of([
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
              ]),
            ),
            createManualMovement: vi.fn(),
          },
        },
      ],
    }).compileComponents();

    fixture = TestBed.createComponent(ManualMovementsPageComponent);
    fixture.detectChanges();
  });

  it('should load movements and enrich them with the product description', () => {
    const content = fixture.nativeElement.textContent as string;

    expect(content).toContain('Movimento manual');
    expect(content).toContain('Produto 001');
    expect(content).toContain('R$');
  });
});

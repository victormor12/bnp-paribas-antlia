import { ComponentFixture, TestBed } from '@angular/core/testing';
import { of } from 'rxjs';

import { ProductCatalogService } from '../../../../core/services/product-catalog.service';
import { ManualMovementFormComponent } from './manual-movement-form.component';

describe('ManualMovementFormComponent', () => {
  let fixture: ComponentFixture<ManualMovementFormComponent>;
  let component: ManualMovementFormComponent;

  const productCatalogService = {
    getProductCosifs: vi.fn(() =>
      of([
        {
          productCode: 'P001',
          cosifCode: 'COSIF000001',
          classificationCode: 'CL0001',
          status: 'A',
          displayLabel: 'COSIF000001 - (CL0001)',
        },
      ]),
    ),
  };

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ManualMovementFormComponent],
      providers: [{ provide: ProductCatalogService, useValue: productCatalogService }],
    }).compileComponents();

    fixture = TestBed.createComponent(ManualMovementFormComponent);
    component = fixture.componentInstance;
    fixture.componentRef.setInput('products', [
      { code: 'P001', description: 'Produto 001', status: 'A' },
      { code: 'P002', description: 'Produto inativo', status: 'I' },
    ]);
    fixture.detectChanges();
  });

  it('should start disabled and enable the fields when Novo is clicked', () => {
    const month = getElement<HTMLInputElement>('#month');
    expect(month.disabled).toBe(true);

    clickButton('Novo');

    expect(getElement<HTMLInputElement>('#month').disabled).toBe(false);
    expect(getElement<HTMLSelectElement>('#cosif').disabled).toBe(true);
  });

  it('should load cosifs and emit a valid creation request', () => {
    const emittedRequests: unknown[] = [];
    component.createRequested.subscribe((request) => emittedRequests.push(request));

    clickButton('Novo');
    setValue('#month', '2');
    setValue('#year', '2019');
    setValue('#product', 'P001');
    fixture.detectChanges();

    expect(productCatalogService.getProductCosifs).toHaveBeenCalledWith('P001');
    expect(getElement<HTMLSelectElement>('#cosif').disabled).toBe(false);

    setValue('#cosif', 'COSIF000001');
    setValue('#amount', '150.75');
    setValue('#description', 'Movimento manual');
    clickButton('Incluir');

    expect(emittedRequests).toEqual([
      {
        month: 2,
        year: 2019,
        productCode: 'P001',
        cosifCode: 'COSIF000001',
        amount: 150.75,
        description: 'Movimento manual',
      },
    ]);
  });

  function getElement<T extends Element>(selector: string): T {
    return fixture.nativeElement.querySelector(selector) as T;
  }

  function clickButton(label: string): void {
    const buttons = Array.from(
      fixture.nativeElement.querySelectorAll('button'),
    ) as HTMLButtonElement[];
    buttons.find((button) => button.textContent?.trim() === label)?.click();
    fixture.detectChanges();
  }

  function setValue(selector: string, value: string): void {
    const element = getElement<HTMLInputElement | HTMLSelectElement | HTMLTextAreaElement>(
      selector,
    );
    element.value = value;
    element.dispatchEvent(new Event(element instanceof HTMLSelectElement ? 'change' : 'input'));
    fixture.detectChanges();
  }
});

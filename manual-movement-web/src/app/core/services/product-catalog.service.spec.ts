import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';

import { ProductCatalogService } from './product-catalog.service';

describe('ProductCatalogService', () => {
  let service: ProductCatalogService;
  let httpTesting: HttpTestingController;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });

    service = TestBed.inject(ProductCatalogService);
    httpTesting = TestBed.inject(HttpTestingController);
  });

  afterEach(() => httpTesting.verify());

  it('should list products', () => {
    const products = [{ code: 'P001', description: 'Produto 001', status: 'A' }];

    service.getProducts().subscribe((response) => expect(response).toEqual(products));

    const request = httpTesting.expectOne('/api/products');
    expect(request.request.method).toBe('GET');
    request.flush(products);
  });

  it('should list cosifs for the selected product', () => {
    const cosifs = [
      {
        productCode: 'P001',
        cosifCode: 'COSIF000001',
        classificationCode: 'CL0001',
        status: 'A',
        displayLabel: 'COSIF000001 - (CL0001)',
      },
    ];

    service.getProductCosifs('P001').subscribe((response) => expect(response).toEqual(cosifs));

    const request = httpTesting.expectOne('/api/products/P001/cosifs');
    expect(request.request.method).toBe('GET');
    request.flush(cosifs);
  });
});

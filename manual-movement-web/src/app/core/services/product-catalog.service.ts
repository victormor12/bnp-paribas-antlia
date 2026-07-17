import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';

import { Product, ProductCosif } from '../models/product.model';

@Injectable({ providedIn: 'root' })
export class ProductCatalogService {
  private readonly http = inject(HttpClient);
  private readonly productsUrl = '/api/products';

  getProducts(): Observable<Product[]> {
    return this.http.get<Product[]>(this.productsUrl);
  }

  getProductCosifs(productCode: string): Observable<ProductCosif[]> {
    const encodedProductCode = encodeURIComponent(productCode);

    return this.http.get<ProductCosif[]>(`${this.productsUrl}/${encodedProductCode}/cosifs`);
  }
}

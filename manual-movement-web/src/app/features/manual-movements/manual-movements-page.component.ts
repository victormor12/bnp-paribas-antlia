import {
  ChangeDetectionStrategy,
  Component,
  inject,
  OnInit,
  signal,
  viewChild,
} from '@angular/core';
import { forkJoin } from 'rxjs';
import { finalize } from 'rxjs/operators';

import {
  CreateManualMovementRequest,
  ManualMovement,
} from '../../core/models/manual-movement.model';
import { Product } from '../../core/models/product.model';
import { ManualMovementService } from '../../core/services/manual-movement.service';
import { ProductCatalogService } from '../../core/services/product-catalog.service';
import { getApiErrorMessage } from '../../core/utils/api-error.util';
import { ManualMovementFormComponent } from './components/manual-movement-form/manual-movement-form.component';
import { ManualMovementsGridComponent } from './components/manual-movements-grid/manual-movements-grid.component';
import { ManualMovementListItem } from './models/manual-movement-list-item.model';

@Component({
  selector: 'app-manual-movements-page',
  imports: [ManualMovementFormComponent, ManualMovementsGridComponent],
  templateUrl: './manual-movements-page.component.html',
  styleUrl: './manual-movements-page.component.scss',
  changeDetection: ChangeDetectionStrategy.OnPush,
})
export class ManualMovementsPageComponent implements OnInit {
  private readonly manualMovementService = inject(ManualMovementService);
  private readonly productCatalogService = inject(ProductCatalogService);
  private readonly movementForm = viewChild(ManualMovementFormComponent);

  protected readonly products = signal<Product[]>([]);
  protected readonly movements = signal<ManualMovementListItem[]>([]);
  protected readonly isLoading = signal(true);
  protected readonly isSubmitting = signal(false);
  protected readonly errorMessage = signal<string | null>(null);
  protected readonly submissionFeedback = signal<{
    type: 'success' | 'error';
    message: string;
  } | null>(null);

  ngOnInit(): void {
    this.loadPageData();
  }

  protected loadPageData(): void {
    this.isLoading.set(true);
    this.errorMessage.set(null);

    forkJoin({
      products: this.productCatalogService.getProducts(),
      movements: this.manualMovementService.getManualMovements(),
    })
      .pipe(finalize(() => this.isLoading.set(false)))
      .subscribe({
        next: ({ products, movements }) => {
          this.products.set(products);
          this.movements.set(this.withProductDescriptions(movements, products));
        },
        error: (error: unknown) => {
          this.errorMessage.set(
            getApiErrorMessage(error, 'Não foi possível carregar os movimentos manuais.'),
          );
        },
      });
  }

  protected createManualMovement(request: CreateManualMovementRequest): void {
    this.isSubmitting.set(true);
    this.submissionFeedback.set(null);

    this.manualMovementService
      .createManualMovement(request)
      .pipe(finalize(() => this.isSubmitting.set(false)))
      .subscribe({
        next: () => {
          this.movementForm()?.resetAfterSuccess();
          this.submissionFeedback.set({
            type: 'success',
            message: 'Movimento incluído com sucesso.',
          });
          this.reloadMovements();
        },
        error: (error: unknown) => {
          this.submissionFeedback.set({
            type: 'error',
            message: getApiErrorMessage(error, 'Não foi possível incluir o movimento.'),
          });
        },
      });
  }

  private reloadMovements(): void {
    this.isLoading.set(true);
    this.errorMessage.set(null);

    this.manualMovementService
      .getManualMovements()
      .pipe(finalize(() => this.isLoading.set(false)))
      .subscribe({
        next: (movements) => {
          this.movements.set(this.withProductDescriptions(movements, this.products()));
        },
        error: (error: unknown) => {
          this.errorMessage.set(
            getApiErrorMessage(error, 'Não foi possível atualizar os movimentos manuais.'),
          );
        },
      });
  }

  private withProductDescriptions(
    movements: ManualMovement[],
    products: Product[],
  ): ManualMovementListItem[] {
    const descriptionsByCode = new Map(
      products.map((product) => [product.code, product.description]),
    );

    return movements.map((movement) => ({
      ...movement,
      productDescription: descriptionsByCode.get(movement.productCode) ?? movement.productCode,
    }));
  }
}

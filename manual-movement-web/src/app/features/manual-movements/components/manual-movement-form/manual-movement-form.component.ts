import {
  ChangeDetectionStrategy,
  Component,
  computed,
  DestroyRef,
  effect,
  inject,
  input,
  output,
  signal,
} from '@angular/core';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { EMPTY } from 'rxjs';
import { catchError, distinctUntilChanged, finalize, switchMap, tap } from 'rxjs/operators';

import { CreateManualMovementRequest } from '../../../../core/models/manual-movement.model';
import { Product, ProductCosif } from '../../../../core/models/product.model';
import { ProductCatalogService } from '../../../../core/services/product-catalog.service';
import { getApiErrorMessage } from '../../../../core/utils/api-error.util';

@Component({
  selector: 'app-manual-movement-form',
  imports: [ReactiveFormsModule],
  templateUrl: './manual-movement-form.component.html',
  styleUrl: './manual-movement-form.component.scss',
  changeDetection: ChangeDetectionStrategy.OnPush,
})
export class ManualMovementFormComponent {
  private readonly formBuilder = inject(FormBuilder);
  private readonly productCatalogService = inject(ProductCatalogService);
  private readonly destroyRef = inject(DestroyRef);

  readonly products = input.required<Product[]>();
  readonly unavailable = input(false);
  readonly submitting = input(false);
  readonly createRequested = output<CreateManualMovementRequest>();

  protected readonly isEditing = signal(false);
  protected readonly isLoadingCosifs = signal(false);
  protected readonly cosifErrorMessage = signal<string | null>(null);
  protected readonly cosifs = signal<ProductCosif[]>([]);
  protected readonly activeProducts = computed(() =>
    this.products().filter((product) => product.status === 'A'),
  );

  protected readonly form = this.formBuilder.group({
    month: this.formBuilder.control<number | null>(null, [
      Validators.required,
      Validators.min(1),
      Validators.max(12),
    ]),
    year: this.formBuilder.control<number | null>(null, [
      Validators.required,
      Validators.min(1),
      Validators.max(9999),
    ]),
    productCode: this.formBuilder.nonNullable.control('', [
      Validators.required,
      Validators.maxLength(4),
    ]),
    cosifCode: this.formBuilder.nonNullable.control('', [
      Validators.required,
      Validators.maxLength(11),
    ]),
    amount: this.formBuilder.control<number | null>(null, [
      Validators.required,
      Validators.min(0.01),
    ]),
    description: this.formBuilder.nonNullable.control('', [
      Validators.required,
      Validators.pattern(/\S/),
      Validators.maxLength(50),
    ]),
  });

  constructor() {
    this.form.disable({ emitEvent: false });

    effect(() => {
      if (this.submitting()) {
        this.form.disable({ emitEvent: false });
      } else if (this.isEditing()) {
        this.form.enable({ emitEvent: false });
        if (!this.form.controls.productCode.value || this.cosifs().length === 0) {
          this.form.controls.cosifCode.disable({ emitEvent: false });
        }
      }
    });

    this.form.controls.productCode.valueChanges
      .pipe(
        distinctUntilChanged(),
        tap(() => this.resetCosif()),
        switchMap((productCode) => this.loadCosifs(productCode)),
        takeUntilDestroyed(this.destroyRef),
      )
      .subscribe({
        next: (cosifs) => {
          this.cosifs.set(cosifs.filter((cosif) => cosif.status === 'A'));
          this.form.controls.cosifCode.enable({ emitEvent: false });
        },
      });
  }

  protected startNewMovement(): void {
    this.isEditing.set(true);
    this.form.reset();
    this.form.enable({ emitEvent: false });
    this.form.controls.cosifCode.disable({ emitEvent: false });
  }

  protected clearForm(): void {
    this.isEditing.set(false);
    this.form.reset();
    this.form.disable({ emitEvent: false });
    this.cosifs.set([]);
    this.cosifErrorMessage.set(null);
  }

  resetAfterSuccess(): void {
    this.clearForm();
  }

  protected submitForm(): void {
    if (this.form.invalid || this.submitting()) {
      this.form.markAllAsTouched();
      return;
    }

    const value = this.form.getRawValue();

    this.createRequested.emit({
      month: value.month!,
      year: value.year!,
      productCode: value.productCode,
      cosifCode: value.cosifCode,
      amount: value.amount!,
      description: value.description.trim(),
    });
  }

  protected isInvalid(controlName: keyof typeof this.form.controls): boolean {
    const control = this.form.controls[controlName];
    return control.invalid && control.touched;
  }

  private loadCosifs(productCode: string) {
    if (!productCode) {
      return EMPTY;
    }

    this.isLoadingCosifs.set(true);
    return this.productCatalogService.getProductCosifs(productCode).pipe(
      catchError((error: unknown) => {
        this.cosifErrorMessage.set(
          getApiErrorMessage(error, 'Não foi possível carregar os códigos Cosif.'),
        );
        return EMPTY;
      }),
      finalize(() => this.isLoadingCosifs.set(false)),
    );
  }

  private resetCosif(): void {
    this.form.controls.cosifCode.reset('', { emitEvent: false });
    this.form.controls.cosifCode.disable({ emitEvent: false });
    this.cosifs.set([]);
    this.cosifErrorMessage.set(null);
  }
}

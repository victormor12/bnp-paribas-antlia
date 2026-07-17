import { CurrencyPipe, DecimalPipe } from '@angular/common';
import { ChangeDetectionStrategy, Component, input } from '@angular/core';

import { ManualMovementListItem } from '../../models/manual-movement-list-item.model';

@Component({
  selector: 'app-manual-movements-grid',
  imports: [CurrencyPipe, DecimalPipe],
  templateUrl: './manual-movements-grid.component.html',
  styleUrl: './manual-movements-grid.component.scss',
  changeDetection: ChangeDetectionStrategy.OnPush,
})
export class ManualMovementsGridComponent {
  readonly movements = input.required<ManualMovementListItem[]>();
}

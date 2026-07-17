import { Routes } from '@angular/router';

export const routes: Routes = [
  {
    path: '',
    loadComponent: () =>
      import('./features/manual-movements/manual-movements-page.component').then(
        (component) => component.ManualMovementsPageComponent,
      ),
  },
  { path: '**', redirectTo: '' },
];

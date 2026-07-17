import { HttpErrorResponse } from '@angular/common/http';

import { getApiErrorMessage } from './api-error.util';

describe('getApiErrorMessage', () => {
  it('should return the API message when available', () => {
    const error = new HttpErrorResponse({
      status: 400,
      error: { message: 'Request validation failed' },
    });

    expect(getApiErrorMessage(error, 'Falha inesperada')).toBe('Request validation failed');
  });

  it('should return a connection message for network errors', () => {
    const error = new HttpErrorResponse({ status: 0 });

    expect(getApiErrorMessage(error, 'Falha inesperada')).toBe(
      'Não foi possível conectar ao serviço. Tente novamente.',
    );
  });
});

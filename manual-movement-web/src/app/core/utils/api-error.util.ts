import { HttpErrorResponse } from '@angular/common/http';

import { ApiError } from '../models/api-error.model';

const CONNECTION_ERROR_MESSAGE = 'Não foi possível conectar ao serviço. Tente novamente.';

export function getApiErrorMessage(error: unknown, fallbackMessage: string): string {
  if (!(error instanceof HttpErrorResponse)) {
    return fallbackMessage;
  }

  if (error.status === 0) {
    return CONNECTION_ERROR_MESSAGE;
  }

  return isApiError(error.error) ? error.error.message : fallbackMessage;
}

function isApiError(value: unknown): value is ApiError {
  return (
    typeof value === 'object' &&
    value !== null &&
    'message' in value &&
    typeof value.message === 'string' &&
    value.message.trim().length > 0
  );
}

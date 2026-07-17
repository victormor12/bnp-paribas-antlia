package com.antlia.challenge.manualmovement.shared.adapter.in.web.response;

import java.time.OffsetDateTime;
import java.util.List;

public record ApiErrorResponse(
    OffsetDateTime timestamp,
    int status,
    String error,
    String message,
    String path,
    List<ApiFieldErrorResponse> fieldErrors
) {
}

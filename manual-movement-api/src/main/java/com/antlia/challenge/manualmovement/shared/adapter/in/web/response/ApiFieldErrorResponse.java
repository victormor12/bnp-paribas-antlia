package com.antlia.challenge.manualmovement.shared.adapter.in.web.response;

public record ApiFieldErrorResponse(
    String field,
    String message
) {
}

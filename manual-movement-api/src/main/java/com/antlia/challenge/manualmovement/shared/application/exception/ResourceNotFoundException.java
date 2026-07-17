package com.antlia.challenge.manualmovement.shared.application.exception;

import com.antlia.challenge.manualmovement.shared.domain.exception.DomainException;

public class ResourceNotFoundException extends DomainException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}

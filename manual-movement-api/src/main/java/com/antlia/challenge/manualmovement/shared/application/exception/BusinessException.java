package com.antlia.challenge.manualmovement.shared.application.exception;

import com.antlia.challenge.manualmovement.shared.domain.exception.DomainException;

public class BusinessException extends DomainException {

    public BusinessException(String message) {
        super(message);
    }
}

package com.antlia.challenge.manualmovement.shared.adapter.in.web;

import com.antlia.challenge.manualmovement.shared.adapter.in.web.response.ApiErrorResponse;
import com.antlia.challenge.manualmovement.shared.adapter.in.web.response.ApiFieldErrorResponse;
import com.antlia.challenge.manualmovement.shared.application.exception.BusinessException;
import com.antlia.challenge.manualmovement.shared.application.exception.ResourceNotFoundException;
import com.antlia.challenge.manualmovement.shared.domain.exception.DomainException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse> handleMethodArgumentNotValid(
        MethodArgumentNotValidException exception,
        HttpServletRequest request
    ) {
        List<ApiFieldErrorResponse> fieldErrors = exception.getBindingResult()
            .getFieldErrors()
            .stream()
            .map(this::toFieldError)
            .toList();

        return ResponseEntity.badRequest().body(
            buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Request validation failed",
                request.getRequestURI(),
                fieldErrors
            )
        );
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleResourceNotFound(
        ResourceNotFoundException exception,
        HttpServletRequest request
    ) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
            buildErrorResponse(
                HttpStatus.NOT_FOUND,
                exception.getMessage(),
                request.getRequestURI(),
                Collections.emptyList()
            )
        );
    }

    @ExceptionHandler({BusinessException.class, DomainException.class})
    public ResponseEntity<ApiErrorResponse> handleBusinessOrDomainError(
        RuntimeException exception,
        HttpServletRequest request
    ) {
        return ResponseEntity.badRequest().body(
            buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                exception.getMessage(),
                request.getRequestURI(),
                Collections.emptyList()
            )
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> handleUnexpectedError(
        Exception exception,
        HttpServletRequest request
    ) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
            buildErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Unexpected internal error",
                request.getRequestURI(),
                Collections.emptyList()
            )
        );
    }

    private ApiErrorResponse buildErrorResponse(
        HttpStatus status,
        String message,
        String path,
        List<ApiFieldErrorResponse> fieldErrors
    ) {
        return new ApiErrorResponse(
            OffsetDateTime.now(),
            status.value(),
            status.getReasonPhrase(),
            message,
            path,
            fieldErrors
        );
    }

    private ApiFieldErrorResponse toFieldError(FieldError fieldError) {
        return new ApiFieldErrorResponse(
            fieldError.getField(),
            fieldError.getDefaultMessage() == null ? "Invalid value" : fieldError.getDefaultMessage()
        );
    }
}

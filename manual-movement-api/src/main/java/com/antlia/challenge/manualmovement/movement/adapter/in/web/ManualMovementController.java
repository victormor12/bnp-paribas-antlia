package com.antlia.challenge.manualmovement.movement.adapter.in.web;

import com.antlia.challenge.manualmovement.movement.adapter.in.web.request.CreateManualMovementRequest;
import com.antlia.challenge.manualmovement.movement.adapter.in.web.response.ManualMovementResponse;
import com.antlia.challenge.manualmovement.movement.application.dto.CreateManualMovementCommand;
import com.antlia.challenge.manualmovement.movement.application.usecase.CreateManualMovementUseCase;
import com.antlia.challenge.manualmovement.movement.application.usecase.ListManualMovementsUseCase;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/manual-movements")
public class ManualMovementController {

    private final ListManualMovementsUseCase listManualMovementsUseCase;
    private final CreateManualMovementUseCase createManualMovementUseCase;

    public ManualMovementController(
        ListManualMovementsUseCase listManualMovementsUseCase,
        CreateManualMovementUseCase createManualMovementUseCase
    ) {
        this.listManualMovementsUseCase = listManualMovementsUseCase;
        this.createManualMovementUseCase = createManualMovementUseCase;
    }

    @GetMapping
    public List<ManualMovementResponse> listManualMovements() {
        return listManualMovementsUseCase.execute()
            .stream()
            .map(manualMovement -> new ManualMovementResponse(
                manualMovement.month(),
                manualMovement.year(),
                manualMovement.launchNumber(),
                manualMovement.productCode(),
                manualMovement.cosifCode(),
                manualMovement.description(),
                manualMovement.movementDate(),
                manualMovement.username(),
                manualMovement.amount()
            ))
            .toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ManualMovementResponse createManualMovement(@Valid @RequestBody CreateManualMovementRequest request) {
        var createdMovement = createManualMovementUseCase.execute(
            new CreateManualMovementCommand(
                request.month(),
                request.year(),
                request.productCode(),
                request.cosifCode(),
                request.description(),
                request.amount()
            )
        );

        return new ManualMovementResponse(
            createdMovement.month(),
            createdMovement.year(),
            createdMovement.launchNumber(),
            createdMovement.productCode(),
            createdMovement.cosifCode(),
            createdMovement.description(),
            createdMovement.movementDate(),
            createdMovement.username(),
            createdMovement.amount()
        );
    }
}

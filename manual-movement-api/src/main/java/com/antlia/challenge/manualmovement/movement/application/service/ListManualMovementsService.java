package com.antlia.challenge.manualmovement.movement.application.service;

import com.antlia.challenge.manualmovement.movement.application.dto.ManualMovementResult;
import com.antlia.challenge.manualmovement.movement.application.usecase.ListManualMovementsUseCase;
import com.antlia.challenge.manualmovement.movement.domain.port.ManualMovementRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ListManualMovementsService implements ListManualMovementsUseCase {

    private final ManualMovementRepository manualMovementRepository;

    public ListManualMovementsService(ManualMovementRepository manualMovementRepository) {
        this.manualMovementRepository = manualMovementRepository;
    }

    @Override
    public List<ManualMovementResult> execute() {
        return manualMovementRepository.findAll()
            .stream()
            .map(manualMovement -> new ManualMovementResult(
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
}

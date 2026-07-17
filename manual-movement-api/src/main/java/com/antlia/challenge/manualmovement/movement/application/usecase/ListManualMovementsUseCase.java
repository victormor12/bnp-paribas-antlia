package com.antlia.challenge.manualmovement.movement.application.usecase;

import com.antlia.challenge.manualmovement.movement.application.dto.ManualMovementResult;

import java.util.List;

public interface ListManualMovementsUseCase {

    List<ManualMovementResult> execute();
}

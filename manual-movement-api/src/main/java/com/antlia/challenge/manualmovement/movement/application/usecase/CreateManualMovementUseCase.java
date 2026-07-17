package com.antlia.challenge.manualmovement.movement.application.usecase;

import com.antlia.challenge.manualmovement.movement.application.dto.CreateManualMovementCommand;
import com.antlia.challenge.manualmovement.movement.application.dto.ManualMovementResult;

public interface CreateManualMovementUseCase {

    ManualMovementResult execute(CreateManualMovementCommand command);
}

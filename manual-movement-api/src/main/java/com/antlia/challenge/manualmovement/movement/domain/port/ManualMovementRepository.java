package com.antlia.challenge.manualmovement.movement.domain.port;

import com.antlia.challenge.manualmovement.movement.domain.model.ManualMovement;

import java.util.List;
import java.util.Optional;

public interface ManualMovementRepository {

    ManualMovement save(ManualMovement manualMovement);

    List<ManualMovement> findAll();

    Optional<Long> findLastLaunchNumberByMonthAndYear(int month, int year);
}

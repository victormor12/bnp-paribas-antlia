package com.antlia.challenge.manualmovement.movement.adapter.out.persistence;

import com.antlia.challenge.manualmovement.movement.adapter.out.persistence.entity.ManualMovementEntity;
import com.antlia.challenge.manualmovement.movement.adapter.out.persistence.entity.ManualMovementId;
import com.antlia.challenge.manualmovement.movement.adapter.out.persistence.repository.SpringDataManualMovementRepository;
import com.antlia.challenge.manualmovement.movement.domain.model.ManualMovement;
import com.antlia.challenge.manualmovement.movement.domain.port.ManualMovementRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JpaManualMovementRepository implements ManualMovementRepository {

    private final SpringDataManualMovementRepository repository;

    public JpaManualMovementRepository(SpringDataManualMovementRepository repository) {
        this.repository = repository;
    }

    @Override
    public ManualMovement save(ManualMovement manualMovement) {
        ManualMovementEntity savedEntity = repository.save(toEntity(manualMovement));
        return toDomain(savedEntity);
    }

    @Override
    public List<ManualMovement> findAll() {
        return repository.findAllByOrderByIdYearDescIdMonthDescIdLaunchNumberDesc()
            .stream()
            .map(this::toDomain)
            .toList();
    }

    @Override
    public Optional<Long> findLastLaunchNumberByMonthAndYear(int month, int year) {
        return repository.findLastLaunchNumberByMonthAndYear(month, year);
    }

    private ManualMovementEntity toEntity(ManualMovement manualMovement) {
        return new ManualMovementEntity(
            new ManualMovementId(
                manualMovement.month(),
                manualMovement.year(),
                manualMovement.launchNumber(),
                manualMovement.productCode(),
                manualMovement.cosifCode()
            ),
            manualMovement.description(),
            manualMovement.movementDate(),
            manualMovement.username(),
            manualMovement.amount()
        );
    }

    private ManualMovement toDomain(ManualMovementEntity entity) {
        return new ManualMovement(
            entity.getId().getMonth(),
            entity.getId().getYear(),
            entity.getId().getLaunchNumber(),
            entity.getId().getProductCode(),
            entity.getId().getCosifCode(),
            entity.getDescription(),
            entity.getMovementDate(),
            entity.getUsername(),
            entity.getAmount()
        );
    }
}

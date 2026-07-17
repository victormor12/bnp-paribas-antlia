package com.antlia.challenge.manualmovement.movement.adapter.out.persistence.repository;

import com.antlia.challenge.manualmovement.movement.adapter.out.persistence.entity.ManualMovementEntity;
import com.antlia.challenge.manualmovement.movement.adapter.out.persistence.entity.ManualMovementId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface SpringDataManualMovementRepository extends JpaRepository<ManualMovementEntity, ManualMovementId> {

    @Query("""
        select max(m.id.launchNumber)
        from ManualMovementEntity m
        where m.id.month = :month
          and m.id.year = :year
        """)
    Optional<Long> findLastLaunchNumberByMonthAndYear(@Param("month") int month, @Param("year") int year);

    List<ManualMovementEntity> findAllByOrderByIdYearDescIdMonthDescIdLaunchNumberDesc();
}

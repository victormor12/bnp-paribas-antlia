package com.antlia.challenge.manualmovement.movement.application.service;

import com.antlia.challenge.manualmovement.movement.application.dto.CreateManualMovementCommand;
import com.antlia.challenge.manualmovement.movement.domain.model.ManualMovement;
import com.antlia.challenge.manualmovement.movement.domain.port.ManualMovementRepository;
import com.antlia.challenge.manualmovement.product.domain.model.Product;
import com.antlia.challenge.manualmovement.product.domain.model.ProductCosif;
import com.antlia.challenge.manualmovement.product.domain.port.ProductCatalogRepository;
import com.antlia.challenge.manualmovement.shared.application.exception.BusinessException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CreateManualMovementServiceTest {

    @Mock
    private ManualMovementRepository manualMovementRepository;

    @Mock
    private ProductCatalogRepository productCatalogRepository;

    @InjectMocks
    private CreateManualMovementService createManualMovementService;

    @Test
    void shouldCreateManualMovementWithNextLaunchNumber() {
        CreateManualMovementCommand command = new CreateManualMovementCommand(
            2,
            2019,
            "P001",
            "COSIF000002",
            "Novo movimento",
            new BigDecimal("99.99")
        );

        when(productCatalogRepository.findProductByCode("P001"))
            .thenReturn(Optional.of(new Product("P001", "Produto 001", "A")));
        when(productCatalogRepository.findCosifByProductAndCode("P001", "COSIF000002"))
            .thenReturn(Optional.of(new ProductCosif("P001", "COSIF000002", "CL0002", "A")));
        when(manualMovementRepository.findLastLaunchNumberByMonthAndYear(2, 2019))
            .thenReturn(Optional.of(2L));
        when(manualMovementRepository.save(any(ManualMovement.class)))
            .thenAnswer(invocation -> invocation.getArgument(0));

        LocalDateTime beforeExecution = LocalDateTime.now().minusSeconds(1);

        var result = createManualMovementService.execute(command);

        LocalDateTime afterExecution = LocalDateTime.now().plusSeconds(1);
        ArgumentCaptor<ManualMovement> captor = ArgumentCaptor.forClass(ManualMovement.class);
        verify(manualMovementRepository).save(captor.capture());
        ManualMovement savedMovement = captor.getValue();

        assertThat(result.launchNumber()).isEqualTo(3L);
        assertThat(result.username()).isEqualTo("TESTE");
        assertThat(result.productCode()).isEqualTo("P001");
        assertThat(result.cosifCode()).isEqualTo("COSIF000002");
        assertThat(result.amount()).isEqualByComparingTo("99.99");
        assertThat(result.movementDate()).isBetween(beforeExecution, afterExecution);

        assertThat(savedMovement.launchNumber()).isEqualTo(3L);
        assertThat(savedMovement.username()).isEqualTo("TESTE");
        assertThat(savedMovement.movementDate()).isBetween(beforeExecution, afterExecution);
    }

    @Test
    void shouldRejectInactiveProduct() {
        CreateManualMovementCommand command = new CreateManualMovementCommand(
            2,
            2019,
            "P001",
            "COSIF000002",
            "Novo movimento",
            new BigDecimal("99.99")
        );

        when(productCatalogRepository.findProductByCode("P001"))
            .thenReturn(Optional.of(new Product("P001", "Produto 001", "I")));

        assertThatThrownBy(() -> createManualMovementService.execute(command))
            .isInstanceOf(BusinessException.class)
            .hasMessage("Product P001 is inactive");

        verify(manualMovementRepository, never()).save(any(ManualMovement.class));
    }
}

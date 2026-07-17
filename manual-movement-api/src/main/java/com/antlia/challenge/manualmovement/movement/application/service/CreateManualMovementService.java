package com.antlia.challenge.manualmovement.movement.application.service;

import com.antlia.challenge.manualmovement.movement.application.dto.CreateManualMovementCommand;
import com.antlia.challenge.manualmovement.movement.application.dto.ManualMovementResult;
import com.antlia.challenge.manualmovement.movement.application.usecase.CreateManualMovementUseCase;
import com.antlia.challenge.manualmovement.movement.domain.model.ManualMovement;
import com.antlia.challenge.manualmovement.movement.domain.port.ManualMovementRepository;
import com.antlia.challenge.manualmovement.product.domain.model.Product;
import com.antlia.challenge.manualmovement.product.domain.model.ProductCosif;
import com.antlia.challenge.manualmovement.product.domain.port.ProductCatalogRepository;
import com.antlia.challenge.manualmovement.shared.application.exception.BusinessException;
import com.antlia.challenge.manualmovement.shared.application.exception.ResourceNotFoundException;
import com.antlia.challenge.manualmovement.shared.domain.exception.DomainException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@Transactional
public class CreateManualMovementService implements CreateManualMovementUseCase {

    private static final String DEFAULT_USERNAME = "TESTE";

    private final ManualMovementRepository manualMovementRepository;
    private final ProductCatalogRepository productCatalogRepository;

    public CreateManualMovementService(
        ManualMovementRepository manualMovementRepository,
        ProductCatalogRepository productCatalogRepository
    ) {
        this.manualMovementRepository = manualMovementRepository;
        this.productCatalogRepository = productCatalogRepository;
    }

    @Override
    public ManualMovementResult execute(CreateManualMovementCommand command) {
        String productCode = normalize(command.productCode(), "Product code is required");
        String cosifCode = normalize(command.cosifCode(), "Cosif code is required");

        Product product = productCatalogRepository.findProductByCode(productCode)
            .orElseThrow(() -> new ResourceNotFoundException("Product not found for code " + productCode));
        validateActiveProduct(product);

        ProductCosif productCosif = productCatalogRepository.findCosifByProductAndCode(productCode, cosifCode)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Cosif not found for product " + productCode + " and code " + cosifCode
            ));
        validateActiveCosif(productCosif);

        long launchNumber = manualMovementRepository.findLastLaunchNumberByMonthAndYear(command.month(), command.year())
            .orElse(0L) + 1;

        ManualMovement manualMovement = new ManualMovement(
            command.month(),
            command.year(),
            launchNumber,
            productCode,
            cosifCode,
            command.description(),
            LocalDateTime.now(),
            DEFAULT_USERNAME,
            command.amount()
        );

        ManualMovement savedMovement = manualMovementRepository.save(manualMovement);
        return toResult(savedMovement);
    }

    private void validateActiveProduct(Product product) {
        if (!product.isActive()) {
            throw new BusinessException("Product " + product.code() + " is inactive");
        }
    }

    private void validateActiveCosif(ProductCosif productCosif) {
        if (!productCosif.isActive()) {
            throw new BusinessException(
                "Cosif " + productCosif.cosifCode() + " is inactive for product " + productCosif.productCode()
            );
        }
    }

    private String normalize(String value, String message) {
        if (value == null || value.isBlank()) {
            throw new DomainException(message);
        }
        return value.trim();
    }

    private ManualMovementResult toResult(ManualMovement manualMovement) {
        return new ManualMovementResult(
            manualMovement.month(),
            manualMovement.year(),
            manualMovement.launchNumber(),
            manualMovement.productCode(),
            manualMovement.cosifCode(),
            manualMovement.description(),
            manualMovement.movementDate(),
            manualMovement.username(),
            manualMovement.amount()
        );
    }
}

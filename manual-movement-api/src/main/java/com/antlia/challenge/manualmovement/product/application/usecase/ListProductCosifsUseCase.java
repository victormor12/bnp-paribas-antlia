package com.antlia.challenge.manualmovement.product.application.usecase;

import com.antlia.challenge.manualmovement.product.application.dto.ProductCosifResult;

import java.util.List;

public interface ListProductCosifsUseCase {

    List<ProductCosifResult> execute(String productCode);
}

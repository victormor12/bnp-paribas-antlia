package com.antlia.challenge.manualmovement.product.application.usecase;

import com.antlia.challenge.manualmovement.product.application.dto.ProductResult;

import java.util.List;

public interface ListProductsUseCase {

    List<ProductResult> execute();
}

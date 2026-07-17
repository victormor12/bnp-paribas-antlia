package com.antlia.challenge.manualmovement.product.adapter.in.web;

import com.antlia.challenge.manualmovement.product.adapter.in.web.response.ProductCosifResponse;
import com.antlia.challenge.manualmovement.product.adapter.in.web.response.ProductResponse;
import com.antlia.challenge.manualmovement.product.application.usecase.ListProductCosifsUseCase;
import com.antlia.challenge.manualmovement.product.application.usecase.ListProductsUseCase;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ListProductsUseCase listProductsUseCase;
    private final ListProductCosifsUseCase listProductCosifsUseCase;

    public ProductController(
        ListProductsUseCase listProductsUseCase,
        ListProductCosifsUseCase listProductCosifsUseCase
    ) {
        this.listProductsUseCase = listProductsUseCase;
        this.listProductCosifsUseCase = listProductCosifsUseCase;
    }

    @GetMapping
    public List<ProductResponse> listProducts() {
        return listProductsUseCase.execute()
            .stream()
            .map(product -> new ProductResponse(
                product.code(),
                product.description(),
                product.status()
            ))
            .toList();
    }

    @GetMapping("/{productCode}/cosifs")
    public List<ProductCosifResponse> listProductCosifs(@PathVariable String productCode) {
        return listProductCosifsUseCase.execute(productCode)
            .stream()
            .map(productCosif -> new ProductCosifResponse(
                productCosif.productCode(),
                productCosif.cosifCode(),
                productCosif.classificationCode(),
                productCosif.status(),
                productCosif.displayLabel()
            ))
            .toList();
    }
}

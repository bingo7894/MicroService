package com.microservice.product_service.service;

import com.microservice.product_service.dto.request.ProductRequest;
import com.microservice.product_service.dto.response.ProductResponse;

import java.util.List;

public interface ProductService {
    void createProduct(ProductRequest productRequest);

    List<ProductResponse> getAllProduct();
}

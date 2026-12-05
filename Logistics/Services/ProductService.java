package com.Logistics.Services;

import java.util.List;

import com.Logistics.Dtos.ProductRequestDto;
import com.Logistics.Dtos.ProductResponseDto;

public interface ProductService {

	 ProductResponseDto createProduct(ProductRequestDto request);

	    ProductResponseDto getProductById(Long id);

	    List<ProductResponseDto> getAllProducts();

	    ProductResponseDto updateProduct(Long id, ProductRequestDto request);

	    void deleteProduct(Long id);
}

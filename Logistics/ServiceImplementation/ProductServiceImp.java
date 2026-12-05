package com.Logistics.ServiceImplementation;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import com.Logistics.Exceptions.ResourceNotFoundException;
import com.Logistics.Repositories.ProductRepository;
import com.Logistics.Services.ProductService;
import com.Logistics.DtoMapper.ProductDtosMapping;
import com.Logistics.Dtos.ProductRequestDto;
import com.Logistics.Dtos.ProductResponseDto;
import com.Logistics.Entities.Product;
import com.Logistics.Exceptions.DuplicateResourceException;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductServiceImp implements ProductService {

    private final ProductRepository productRepository;
    private final ProductDtosMapping productMapping;

    // Create Product
    @Override
    public ProductResponseDto createProduct(ProductRequestDto request) {

        if (productRepository.existsBySku(request.getSku())) {
            throw new DuplicateResourceException(
                "Product SKU already exists: " + request.getSku()
            );
        }

        Product product = productMapping.toEntity(request);

        Product savedProduct = productRepository.save(product);

        return productMapping.toResponseDto(savedProduct);
    }

    // Get Product By ID
    @Override
    @Transactional(readOnly = true)
    public ProductResponseDto getProductById(Long id) {

        Product product = productRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Product not found with ID: " + id
            ));

        return productMapping.toResponseDto(product);
    }

    // Get All Products
    @Override
    @Transactional(readOnly = true)
    public List<ProductResponseDto> getAllProducts() {

        return productRepository.findAll()
            .stream()
            .map(productMapping::toResponseDto)
            .toList();
    }

    // Update Product
    @Override
    public ProductResponseDto updateProduct(Long id, ProductRequestDto request) {

        Product product = productRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Product not found with ID: " + id
            ));

        if (!product.getSku().equals(request.getSku())
                && productRepository.existsBySku(request.getSku())) {

            throw new DuplicateResourceException(
                "Product SKU already exists: " + request.getSku()
            );
        }

        product.setSku(request.getSku());
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setUnitPrice(request.getUnitPrice());

        Product updatedProduct = productRepository.save(product);

        return productMapping.toResponseDto(updatedProduct);
    }

    // Delete Product
    @Override
    public void deleteProduct(Long id) {

        Product product = productRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Product not found with ID: " + id
            ));

        productRepository.delete(product);
    }
}


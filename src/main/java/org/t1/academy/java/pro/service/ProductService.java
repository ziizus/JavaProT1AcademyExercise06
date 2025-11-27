package org.t1.academy.java.pro.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.t1.academy.java.pro.dto.ProductDto;
import org.t1.academy.java.pro.mapper.ProductMapper;
import org.t1.academy.java.pro.repository.ProductRepository;

import java.util.List;

@Transactional(readOnly = true)
@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductMapper productMapper;
    private final ProductRepository productRepository;

    public ProductDto getProductById(Long id) {
        return productRepository.findById(id).map(productMapper::toProductDto).orElseThrow(() ->
                new EntityNotFoundException("Product with entered id not found. Id: %d".formatted(id)));
    }

    public List<ProductDto> getProductsByUserId(Long userId) {
        return productRepository.findByUserId(userId).stream().map(productMapper::toProductDto).toList();
    }

    @Transactional
    public ProductDto saveProduct(ProductDto product) {
        return productMapper.toProductDto(productRepository.save(productMapper.toEntity(product)));
    }

}

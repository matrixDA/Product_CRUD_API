package com.elkabani.firstspringboot.controllers;

import com.elkabani.firstspringboot.Dtos.CreateProductRequest;
import com.elkabani.firstspringboot.Dtos.ProductDto;
import com.elkabani.firstspringboot.mappers.ProductMapper;
import com.elkabani.firstspringboot.repositories.CategoryRepository;
import com.elkabani.firstspringboot.repositories.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final CategoryRepository categoryRepository;

    @GetMapping
    public List<ProductDto> getAllProducts(@RequestParam(name = "categoryId",
            required = false) Integer categoryId) {

        if (categoryId != null) {
            return productRepository.findAll().stream().filter(product ->
                    product.getCategory().getId().equals(categoryId)).
                    map(product -> productMapper.toDto(product)).toList();
        }

        return productRepository.findAll().stream()
                .map(product -> productMapper.toDto(product)).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getProductById(@PathVariable Long id) {
        var product = productRepository.findById(id).orElse(null);

        if (product == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(productMapper.toDto(product));
    }

    @PostMapping
    public ProductDto createProduct(@RequestBody CreateProductRequest data) {
        Long categoryIdLong = data.getCategoryId() == null ? null : data.getCategoryId().longValue();
        if (categoryIdLong == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "categoryId is required");
        }

        var category = categoryRepository.findById(categoryIdLong)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found"));

        var product = productMapper.toEntity(data);
        product.setCategory(category);

        productRepository.save(product);
        var productDto = productMapper.toDto(product);
        return productDto;

    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductDto> updateProduct(@PathVariable Long id, @RequestBody ProductDto request) {

        var product = productRepository.findById(id).orElse(null);
        if (product == null) {
            return  ResponseEntity.notFound().build();
        }

        productMapper.update(request, product);
        productRepository.save(product);
        var productDto = productMapper.toDto(product);
        return ResponseEntity.ok(productDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        var product = productRepository.findById(id).orElse(null);
        if (product == null) {
            return ResponseEntity.notFound().build();
        }

        productRepository.delete(product);
        return ResponseEntity.noContent().build();
    }
}

package com.elkabani.firstspringboot.services;

import com.elkabani.firstspringboot.entities.Category;
import com.elkabani.firstspringboot.entities.Product;
import com.elkabani.firstspringboot.repositories.CategoryRepository;
import com.elkabani.firstspringboot.repositories.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    @Transactional
    public void createCategoryWithProducts(){
//        var category = Category.builder()
//                .name("Electronics")
//                .build();
//
//        var product = Product.builder()
//                .name("Camera")
//                .description("A high-resolution digital camera")
//                .price(199.99)
//                .build();
//
//        category.addProduct(product);
//        categoryRepository.save(category);
//

        var product = Product.builder()
                .name("Legos")
                .description("Building blocks for kids")
                .price(125.87)
                .build();

        var category = categoryRepository.findById(4L).orElseThrow();

        category.addProduct(product);
        categoryRepository.save(category);


//        var category = Category.builder()
//                .name("Toys")
//                .build();
//
//        var product = Product.builder()
//                .name("Hot Wheels")
//                .description("Miniature toy cars")
//                .price(10.89)
//                .build();
//
//        category.addProduct(product);
//        categoryRepository.save(category);
   }

    @Transactional
   public void deleteCategory() {
        var category = categoryRepository.findById(1L).orElseThrow();
        var product = category.getProducts().stream().
                filter(p -> p.getName().equals("Headphones"))
                .findFirst().orElseThrow();
        category.removeProduct(product);
        categoryRepository.save(category);
    }
}

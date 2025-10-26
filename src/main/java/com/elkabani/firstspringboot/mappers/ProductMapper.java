package com.elkabani.firstspringboot.mappers;

import com.elkabani.firstspringboot.Dtos.CreateProductRequest;
import com.elkabani.firstspringboot.Dtos.ProductDto;
import com.elkabani.firstspringboot.entities.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    @Mapping(source = "category.id", target = "categoryId")
    ProductDto toDto(Product product);
    Product toEntity(CreateProductRequest request);
    @Mapping(target = "id", ignore = true)
    void update(ProductDto productDto, @MappingTarget Product product);
}

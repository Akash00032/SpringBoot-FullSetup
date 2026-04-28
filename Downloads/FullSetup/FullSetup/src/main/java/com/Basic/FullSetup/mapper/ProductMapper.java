package com.Basic.FullSetup.mapper;

import com.Basic.FullSetup.dto.ProductDTO;
import com.Basic.FullSetup.entity.Category;
import com.Basic.FullSetup.entity.Product;

public class ProductMapper {

    // Entity to DTO
    public static ProductDTO toProductDTO(Product product) {
        return new ProductDTO(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getCategory().getId()
        );
    }

    // DTO to Entity
    public static Product toProduct(ProductDTO productDTO, Category category) {
       Product product = new Product();
       product.setName(productDTO.getName());
       product.setDescription(productDTO.getDescription());
       product.setPrice(productDTO.getPrice());
       product.setCategory(category);

       return product;

    }
}


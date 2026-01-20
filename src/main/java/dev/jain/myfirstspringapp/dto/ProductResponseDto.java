package dev.jain.myfirstspringapp.dto;

import dev.jain.myfirstspringapp.models.Product;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductResponseDto {
    private Long productId;
    private String name;
    private String description;
    private Double price;
    private String category;
}

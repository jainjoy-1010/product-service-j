package dev.jain.myfirstspringapp.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class CreateProductRequestDto {

    private String name;
    private String description;
    private Double price;
    private String category;

}
/*
use these for put complete update
@NotNull for int and long
@NotBlank for String
 */
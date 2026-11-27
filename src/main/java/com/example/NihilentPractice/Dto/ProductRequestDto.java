package com.example.NihilentPractice.Dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductRequestDto {


    @NotBlank(message = "Product name is required")
    @Size(min=3,message = "Product name must be at least 3 letters")
    private String name;


    @Positive(message = "Stock must be positive")
    private Integer stock;

    @Positive(message = "Prize must be positive")
    private BigDecimal price;
}

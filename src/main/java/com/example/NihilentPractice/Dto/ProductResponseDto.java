package com.example.NihilentPractice.Dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductResponseDto {
    private Long prodId;

    private String name;

    private Integer stock;

    private BigDecimal price;
}

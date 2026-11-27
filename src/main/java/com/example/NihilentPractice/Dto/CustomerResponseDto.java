package com.example.NihilentPractice.Dto;

import jakarta.persistence.Column;
import lombok.Data;

@Data
public class CustomerResponseDto {

    private Long custId;

    private String name;


    private String email;

    private String phoneNumber;

    private String address;
}

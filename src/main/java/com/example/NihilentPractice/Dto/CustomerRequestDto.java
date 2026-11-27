package com.example.NihilentPractice.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CustomerRequestDto {


    @NotBlank(message = "Name is required")
    @Size(min = 2 , max = 20, message = ("name must be between 2 to 20 characters"))
    private String name;

    @NotBlank(message = "Email is required")

    private String email;

    @NotBlank(message = "Phone Number is required")
    @Pattern(
            regexp = "^[0-9]{10}$",
            message = "Phone number must contain exactly 10 digits"
    )
    private String phoneNumber;

    @NotBlank(message = "Address is required")
    @Size(min = 5 , max = 20, message = ("Address must be between 2 to 20 characters"))
    private String address;
}

package com.example.NihilentPractice.service;

import com.example.NihilentPractice.Dto.CustomerRequestDto;
import com.example.NihilentPractice.Dto.CustomerResponseDto;
import jakarta.validation.Valid;

import java.util.List;

public interface CustomerService {
    List<CustomerResponseDto> getAllCustomer();

    CustomerRequestDto createCustomer(CustomerRequestDto customerRequestDto);

    CustomerResponseDto getCustomerById(Long custId);

    CustomerRequestDto updateCustomerById(Long custId, @Valid CustomerRequestDto requestDto);
}

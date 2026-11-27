package com.example.NihilentPractice.controller;

import com.example.NihilentPractice.Dto.CustomerRequestDto;
import com.example.NihilentPractice.Dto.CustomerResponseDto;
import com.example.NihilentPractice.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor

public class CustomerController {

    private final CustomerService customerService;

    @GetMapping
    public ResponseEntity<List<CustomerResponseDto>> getAllCustomer(){
        List<CustomerResponseDto> dto = customerService.getAllCustomer();
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<CustomerRequestDto> createCustomer(@Valid  @RequestBody CustomerRequestDto customerRequestDto){
        CustomerRequestDto dto = customerService.createCustomer(customerRequestDto);
        return new ResponseEntity<>(dto, HttpStatus.CREATED);
    }

    @GetMapping("/{custId}")

    public ResponseEntity<CustomerResponseDto> getCustomerById(@PathVariable Long custId){
        CustomerResponseDto dto = customerService.getCustomerById(custId);

        return ResponseEntity.ok(dto);
    }

    @PutMapping("/{custId}")

    public ResponseEntity<CustomerRequestDto> updateCustomerById(@PathVariable Long custId, @Valid @RequestBody CustomerRequestDto requestDto){
        CustomerRequestDto dto = customerService.updateCustomerById(custId,requestDto);
        return ResponseEntity.ok(dto);
    }



}

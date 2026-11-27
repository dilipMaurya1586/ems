package com.example.NihilentPractice.service.Imple;


import com.example.NihilentPractice.Dto.CustomerRequestDto;
import com.example.NihilentPractice.Dto.CustomerResponseDto;
import com.example.NihilentPractice.entity.Customer;
import com.example.NihilentPractice.exception.ResourceNotFoundException;
import com.example.NihilentPractice.repository.CustomerRepository;
import com.example.NihilentPractice.service.CustomerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerServiceImple implements CustomerService {

    private final CustomerRepository customerRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<CustomerResponseDto> getAllCustomer() {

       List <Customer> customer = customerRepository.findAll();

       return customer.stream()
               .map(customer1 ->
                       modelMapper.map(customer1, CustomerResponseDto.class))
               .collect(Collectors.toList());
    }

    @Override
    public CustomerRequestDto createCustomer(CustomerRequestDto customerRequestDto) {
        log.info("Creating customer with name and id : {}",customerRequestDto.getName());
        if(customerRepository.existsByEmail(customerRequestDto.getEmail())){
            throw  new ResourceNotFoundException("Email already exist");
        }

        if(customerRepository.existsByPhoneNumber(customerRequestDto.getPhoneNumber())){
            throw  new ResourceNotFoundException("Phone Number already exist");
        }
        Customer customer = modelMapper.map(customerRequestDto,Customer.class);

        customerRepository.save(customer);

        return modelMapper.map(customer, CustomerRequestDto.class);
    }

    @Override
    public CustomerResponseDto getCustomerById(Long custId) {

        log.info("Getting customer with id : {}",custId);

        Customer customer = customerRepository.findById(custId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id "+custId));

        return modelMapper.map(customer, CustomerResponseDto.class);


    }

    @Override
    public CustomerRequestDto updateCustomerById(Long custId, CustomerRequestDto requestDto) {

        log.info("Updating  customer with name: {} and id : {}",requestDto.getName() ,custId);

        Customer customer = customerRepository.findById(custId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer  not found with id :"+ custId));

        modelMapper.map(requestDto,customer);

        Customer updatedCustomer = customerRepository.save(customer);

        return modelMapper.map(updatedCustomer, CustomerRequestDto.class);


    }


}

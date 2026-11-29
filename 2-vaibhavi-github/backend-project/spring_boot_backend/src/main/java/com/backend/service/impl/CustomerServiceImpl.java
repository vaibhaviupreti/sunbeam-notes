package com.backend.service.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.backend.dtos.CustomerReqDTO;
import com.backend.dtos.CustomerRespDTO;
import com.backend.entities.Customer;
import com.backend.repository.CustomerRepository;
import com.backend.service.CustomerService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder; // ✅ important

    @Override
    public CustomerRespDTO registerCustomer(CustomerReqDTO dto) {

        // map basic fields
        Customer customer = modelMapper.map(dto, Customer.class);

        // ✅ ENCODE PASSWORD BEFORE SAVING
        customer.setPassword(
                passwordEncoder.encode(dto.getPassword())
        );

        Customer savedCustomer = customerRepository.save(customer);

        // return response without password
        return modelMapper.map(savedCustomer, CustomerRespDTO.class);
    }

    @Override
    public List<CustomerRespDTO> getAllCustomers() {
        return customerRepository.findAll()
                .stream()
                .map(c -> modelMapper.map(c, CustomerRespDTO.class))
                .toList();
    }

    @Override
    public CustomerRespDTO getCustomerById(Long customerId) {
        return customerRepository.findById(customerId)
                .map(c -> modelMapper.map(c, CustomerRespDTO.class))
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }
}

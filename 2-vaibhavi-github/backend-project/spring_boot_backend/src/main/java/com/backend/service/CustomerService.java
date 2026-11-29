package com.backend.service;

import java.util.List;
//import com.backend.dtos.ApiResponse;
//import com.backend.dtos.CustomerRegDTO;
import com.backend.dtos.CustomerReqDTO;
import com.backend.dtos.CustomerRespDTO;

public interface CustomerService {
    CustomerRespDTO registerCustomer(CustomerReqDTO dto);
    List<CustomerRespDTO> getAllCustomers();
    CustomerRespDTO getCustomerById(Long customerId);
//    ApiResponse updateCustomer(Long customerId, CustomerReqDTO dto);
}

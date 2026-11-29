package com.backend.service;

import java.util.List;
//import com.backend.dtos.ApiResponse;
import com.backend.dtos.ServiceTypeReqDTO;
import com.backend.dtos.ServiceTypeRespDTO;

public interface ServiceTypeService {
    ServiceTypeRespDTO addService(ServiceTypeReqDTO dto);
    List<ServiceTypeRespDTO> getAllServices();
    ServiceTypeRespDTO getServiceById(Long serviceId);
//    ApiResponse updateService(Long serviceId, ServiceTypeReqDTO dto);
}

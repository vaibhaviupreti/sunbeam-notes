// ServiceTypeServiceImpl.java
package com.backend.service.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

//import com.backend.dtos.ServiceTypeDTO;
import com.backend.dtos.ServiceTypeReqDTO;
import com.backend.dtos.ServiceTypeRespDTO;
import com.backend.entities.ServiceType;
import com.backend.repository.ServiceTypeRepository;
import com.backend.service.ServiceTypeService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
@Transactional
public class ServiceTypeServiceImpl implements ServiceTypeService {

    private final ServiceTypeRepository serviceTypeRepository;
    private final ModelMapper modelMapper;

    @Override
    public ServiceTypeRespDTO addService(ServiceTypeReqDTO dto) {
        ServiceType service = modelMapper.map(dto, ServiceType.class);
        return modelMapper.map(serviceTypeRepository.save(service), ServiceTypeRespDTO.class);
    }

    @Override
    public List<ServiceTypeRespDTO> getAllServices() {
        return serviceTypeRepository.findAll()
                .stream()
                .map(s -> modelMapper.map(s, ServiceTypeRespDTO.class))
                .toList();
    }

	@Override
	public ServiceTypeRespDTO getServiceById(Long serviceId) {
		// TODO Auto-generated method stub
		return null;
	}
}

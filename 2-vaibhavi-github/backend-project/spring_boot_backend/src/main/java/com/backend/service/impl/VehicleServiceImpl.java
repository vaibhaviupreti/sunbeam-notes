// VehicleServiceImpl.java
package com.backend.service.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.backend.dtos.VehicleReqDTO;
import com.backend.dtos.VehicleRespDTO;
//import com.backend.dtos.VehicleDTO;
import com.backend.entities.Vehicle;
import com.backend.repository.VehicleRepository;
import com.backend.service.VehicleService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;
    private final ModelMapper modelMapper;

    @Override
    public VehicleRespDTO addVehicle(VehicleReqDTO dto) {
        Vehicle vehicle = modelMapper.map(dto, Vehicle.class);
        return modelMapper.map(vehicleRepository.save(vehicle), VehicleRespDTO.class);
    }

    @Override
    public List<VehicleRespDTO> getAllVehicles() {
        return vehicleRepository.findAll()
                .stream()
                .map(v -> modelMapper.map(v, VehicleRespDTO.class))
                .toList();
    }

	@Override
	public VehicleRespDTO getVehicleById(Long vehicleId) {
		// TODO Auto-generated method stub
		return null;
	}
}

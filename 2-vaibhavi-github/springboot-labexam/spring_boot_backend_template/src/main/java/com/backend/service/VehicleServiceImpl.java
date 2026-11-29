package com.backend.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.backend.custom_exceptions.ResourceNotFoundException;
import com.backend.dtos.ApiResponse;
import com.backend.dtos.VehiclePurchaseDTO;
import com.backend.dtos.VehicleResponseDTO;
import com.backend.dtos.VehicleSalesReportDTO;
import com.backend.dtos.VehicleUpdateDTO;
import com.backend.entities.User;
import com.backend.entities.Vehicle;
import com.backend.repository.UserRepository;
import com.backend.repository.VehicleRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Override
    public VehicleResponseDTO purchaseVehicle(VehiclePurchaseDTO dto) {

        // 1️⃣ Validate User existence
        User user = userRepository.findById(dto.getUid())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + dto.getUid()));

        // 2️⃣ DTO → Entity
        Vehicle vehicle = modelMapper.map(dto, Vehicle.class);

        // 3️⃣ Set relationship
        vehicle.setUser(user);

        // 4️⃣ Save vehicle
        Vehicle savedVehicle = vehicleRepository.save(vehicle);

        // 5️⃣ Entity → Response DTO
        VehicleResponseDTO response = modelMapper.map(savedVehicle, VehicleResponseDTO.class);
        response.setUserName(user.getUserName());

        return response;
    }

	@Override
	 public List<VehicleResponseDTO> getVehiclesByUserId(Long uid) {

        List<Vehicle> vehicles = vehicleRepository.findByUserUid(uid);

        if (vehicles.isEmpty()) {
            throw new ResourceNotFoundException(
                "No vehicles found for user id " + uid
            );
        }

        return vehicles.stream()
                .map(v -> modelMapper.map(v, VehicleResponseDTO.class))
                .collect(Collectors.toList());
    }
	
	@Override
	public ApiResponse deleteVehiclesByUserName(String userName) {

	    User user = userRepository.findByUserName(userName)
	            .orElseThrow(() ->
	                new ResourceNotFoundException("User not found with name " + userName)
	            );

	    int deletedCount = vehicleRepository.deleteByUserUid(user.getUid());

	    if (deletedCount == 0) {
	        throw new ResourceNotFoundException(
	            "No vehicles found for user " + userName
	        );
	    }

	    return new ApiResponse(
	        "SUCCESS",
	        deletedCount + " vehicle(s) deleted for user " + userName
	    );
	}
	
	@Override
	public List<VehicleSalesReportDTO> getSalesReportByDate(LocalDate date) {

	    List<VehicleSalesReportDTO> report =
	            vehicleRepository.getSalesReportByDate(date);

	    if (report.isEmpty()) {
	        throw new ResourceNotFoundException(
	            "No vehicles sold on date " + date
	        );
	    }

	    return report;
	}
	
	@Override
	public VehicleResponseDTO updateVehicle(Long vehicleId, VehicleUpdateDTO dto) {

	    Vehicle vehicle = vehicleRepository.findById(vehicleId)
	            .orElseThrow(() -> 
	                new ResourceNotFoundException("Vehicle not found with id " + vehicleId));

	    // update allowed fields
	    vehicle.setModel(dto.getModel());
	    vehicle.setCompany(dto.getCompany());
	    vehicle.setVehicleType(dto.getVehicleType());
	    vehicle.setPurchaseDate(dto.getPurchaseDate());

	    Vehicle updatedVehicle = vehicleRepository.save(vehicle);

//	    return new VehicleResponseDTO(
//	            updatedVehicle.getId(),
//	            updatedVehicle.getModel(),
//	            updatedVehicle.getCompany(),
//	            updatedVehicle.getVehicleType(),
//	            updatedVehicle.getVehicleRegNo(),
//	            updatedVehicle.getPurchaseDate(),
//	            updatedVehicle.getUser().getUserName()
//	    );
	    VehicleResponseDTO response =
	            modelMapper.map(updatedVehicle, VehicleResponseDTO.class);

	    response.setUserName(updatedVehicle.getUser().getUserName());

	    return response;

	}



}

package com.backend.service;

import java.util.List;
//import com.backend.dtos.ApiResponse;
import com.backend.dtos.VehicleReqDTO;
import com.backend.dtos.VehicleRespDTO;

public interface VehicleService {
    VehicleRespDTO addVehicle(VehicleReqDTO dto);
    List<VehicleRespDTO> getAllVehicles();
    VehicleRespDTO getVehicleById(Long vehicleId);
//    ApiResponse updateVehicle(Long vehicleId, VehicleReqDTO dto);
}

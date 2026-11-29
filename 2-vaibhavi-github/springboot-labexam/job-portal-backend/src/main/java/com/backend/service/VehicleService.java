package com.backend.service;

import java.time.LocalDate;
import java.util.List;

import com.backend.dtos.ApiResponse;
import com.backend.dtos.VehiclePurchaseDTO;
import com.backend.dtos.VehicleResponseDTO;
import com.backend.dtos.VehicleSalesReportDTO;
import com.backend.dtos.VehicleUpdateDTO;

public interface VehicleService {
	 List<VehicleResponseDTO> getVehiclesByUserId(Long uid);

    VehicleResponseDTO purchaseVehicle(VehiclePurchaseDTO dto);
    ApiResponse deleteVehiclesByUserName(String userName);
    List<VehicleSalesReportDTO> getSalesReportByDate(LocalDate date);
    VehicleResponseDTO updateVehicle(Long vehicleId, VehicleUpdateDTO dto);
}

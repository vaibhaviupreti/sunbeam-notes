package com.backend.controller;

import jakarta.validation.Valid;

import java.time.LocalDate;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.backend.dtos.VehiclePurchaseDTO;
import com.backend.dtos.VehicleResponseDTO;
import com.backend.dtos.VehicleUpdateDTO;
import com.backend.service.VehicleService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/vehicles")
@RequiredArgsConstructor
public class VehicleController {

    private final VehicleService vehicleService;

    // 1️⃣ Purchase Vehicle - add row in vehicle table
    @PostMapping
    public ResponseEntity<VehicleResponseDTO> purchaseVehicle(
            @RequestBody @Valid VehiclePurchaseDTO dto) {

        VehicleResponseDTO response = vehicleService.purchaseVehicle(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @GetMapping("/user/{uid}")
    public ResponseEntity<?> getVehiclesByUser(@PathVariable Long uid) {
        try {
            return ResponseEntity.ok(vehicleService.getVehiclesByUserId(uid));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }
    
    @DeleteMapping("/user/{userName}")
    public ResponseEntity<?> deleteVehiclesByUserName(
            @PathVariable String userName) {
        try {
            return ResponseEntity.ok(
                vehicleService.deleteVehiclesByUserName(userName)
            );
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }
    
    @GetMapping("/report/{date}")
    public ResponseEntity<?> getSalesReport(
            @PathVariable String date) {

        try {
            LocalDate purchaseDate = LocalDate.parse(date);
            return ResponseEntity.ok(
                vehicleService.getSalesReportByDate(purchaseDate)
            );
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }
    
    @PutMapping("/vehicles/{id}")
    public ResponseEntity<VehicleResponseDTO> updateVehicle(
            @PathVariable Long id,
            @RequestBody VehicleUpdateDTO dto) {

        return ResponseEntity.ok(vehicleService.updateVehicle(id, dto));
    }




}

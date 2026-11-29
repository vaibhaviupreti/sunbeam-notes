package com.backend.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.backend.dtos.VehicleReqDTO;
import com.backend.dtos.VehicleRespDTO;
import com.backend.service.VehicleService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/vehicles")
@RequiredArgsConstructor
public class VehicleController {

    private final VehicleService vehicleService;

    @PostMapping
    public ResponseEntity<?> addVehicle(@RequestBody VehicleReqDTO dto) {
        return ResponseEntity.ok(vehicleService.addVehicle(dto));
    }

    @GetMapping
    public ResponseEntity<List<VehicleRespDTO>> getAllVehicles() {
        return ResponseEntity.ok(vehicleService.getAllVehicles());
    }
}

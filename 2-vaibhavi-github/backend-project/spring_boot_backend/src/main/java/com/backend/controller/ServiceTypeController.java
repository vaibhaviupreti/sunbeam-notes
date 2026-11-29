package com.backend.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.backend.dtos.ServiceTypeReqDTO;
import com.backend.dtos.ServiceTypeRespDTO;
import com.backend.service.ServiceTypeService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/services")
@RequiredArgsConstructor
public class ServiceTypeController {

    private final ServiceTypeService serviceTypeService;

    @PostMapping
    public ResponseEntity<?> addService(@RequestBody ServiceTypeReqDTO dto) {
        return ResponseEntity.ok(serviceTypeService.addService(dto));
    }

    @GetMapping
    public ResponseEntity<List<ServiceTypeRespDTO>> getAllServices() {
        return ResponseEntity.ok(serviceTypeService.getAllServices());
    }
}

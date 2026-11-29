package com.backend.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.backend.dtos.StaffReqDTO;
import com.backend.dtos.StaffRespDTO;
import com.backend.service.StaffService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/staff")
@RequiredArgsConstructor
public class StaffController {

    private final StaffService staffService;

    @PostMapping
    public ResponseEntity<?> addStaff(@RequestBody StaffReqDTO dto) {
        return ResponseEntity.ok(staffService.addStaff(dto));
    }

    @GetMapping
    public ResponseEntity<List<StaffRespDTO>> getAllStaff() {
        return ResponseEntity.ok(staffService.getAllStaff());
    }
}

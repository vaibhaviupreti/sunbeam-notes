package com.backend.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.backend.dtos.AddressReqDTO;
import com.backend.dtos.AddressRespDTO;
import com.backend.service.AddressService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/addresses")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService addressService;

    @PostMapping
    public ResponseEntity<?> addAddress(@RequestBody AddressReqDTO dto) {
        return ResponseEntity.ok(addressService.addAddress(dto));
    }

    @GetMapping
    public ResponseEntity<List<AddressRespDTO>> getAllAddresses() {
        return ResponseEntity.ok(addressService.getAllAddresses());
    }
}

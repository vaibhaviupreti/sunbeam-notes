package com.backend.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.backend.dtos.AddressReqDTO;
import com.backend.dtos.AddressRespDTO;
import com.backend.entities.Address;
import com.backend.repository.AddressRepository;
import com.backend.service.AddressService;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService {

    private final AddressRepository addressRepository;
    private final ModelMapper modelMapper;

    @Override
    public AddressRespDTO addAddress(AddressReqDTO dto) {
        Address address = modelMapper.map(dto, Address.class);
        Address savedAddress = addressRepository.save(address);
        return modelMapper.map(savedAddress, AddressRespDTO.class);
    }

    @Override
    public List<AddressRespDTO> getAllAddresses() {
        return addressRepository.findAll()
                .stream()
                .map(address -> modelMapper.map(address, AddressRespDTO.class))
                .collect(Collectors.toList());
    }
}

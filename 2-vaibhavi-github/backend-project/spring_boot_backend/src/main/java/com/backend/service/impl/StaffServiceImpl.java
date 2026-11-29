// StaffServiceImpl.java
package com.backend.service.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

//import com.backend.dtos.StaffDTO;
import com.backend.dtos.StaffReqDTO;
import com.backend.dtos.StaffRespDTO;
import com.backend.entities.Staff;
import com.backend.repository.StaffRepository;
import com.backend.service.StaffService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class StaffServiceImpl implements StaffService {

    private final StaffRepository staffRepository;
    private final ModelMapper modelMapper;

    @Override
    public StaffRespDTO addStaff(StaffReqDTO dto) {
        Staff staff = modelMapper.map(dto, Staff.class);
        return modelMapper.map(staffRepository.save(staff), StaffRespDTO.class);
    }

    @Override
    public List<StaffRespDTO> getAllStaff() {
        return staffRepository.findAll()
                .stream()
                .map(s -> modelMapper.map(s, StaffRespDTO.class))
                .toList();
    }

	@Override
	public StaffRespDTO getStaffById(Long staffId) {
		// TODO Auto-generated method stub
		return null;
	}
}

package com.backend.service;

import java.util.List;
//import com.backend.dtos.ApiResponse;
import com.backend.dtos.StaffReqDTO;
import com.backend.dtos.StaffRespDTO;

public interface StaffService {
    StaffRespDTO addStaff(StaffReqDTO dto);
    List<StaffRespDTO> getAllStaff();
    StaffRespDTO getStaffById(Long staffId);
//    ApiResponse updateStaff(Long staffId, StaffReqDTO dto);
}

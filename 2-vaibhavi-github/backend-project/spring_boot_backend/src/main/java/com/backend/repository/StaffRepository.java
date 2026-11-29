package com.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.backend.entities.Staff;
import com.backend.entities.StaffRole;

import java.util.List;

public interface StaffRepository extends JpaRepository<Staff, Long> {
    List<Staff> findByRole(StaffRole role);

    List<Staff> findByActiveTrue();
}

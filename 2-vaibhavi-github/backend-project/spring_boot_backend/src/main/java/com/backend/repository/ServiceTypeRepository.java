package com.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.backend.entities.ServiceType;

import java.util.List;

public interface ServiceTypeRepository extends JpaRepository<ServiceType, Long> {
    List<ServiceType> findByActiveTrue();
}

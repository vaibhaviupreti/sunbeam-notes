package com.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.backend.entities.Vehicle;

import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    List<Vehicle> findByActiveTrue();
}

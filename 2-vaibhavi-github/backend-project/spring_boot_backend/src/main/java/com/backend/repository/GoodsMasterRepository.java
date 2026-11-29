package com.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.backend.entities.GoodsMaster;

import java.util.List;

public interface GoodsMasterRepository extends JpaRepository<GoodsMaster, Long> {
    List<GoodsMaster> findByActiveTrue();
}

package com.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.backend.entities.BookingAssignment;

import java.util.List;

public interface BookingAssignmentRepository extends JpaRepository<BookingAssignment, Long> {
    List<BookingAssignment> findByBookingId(Long bookingId);

    List<BookingAssignment> findByStaffId(Long staffId);
}

package com.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.backend.entities.Payment;
import com.backend.entities.PaymentStatus;

import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByBookingId(Long bookingId);

    List<Payment> findByPaymentStatus(PaymentStatus status);
}

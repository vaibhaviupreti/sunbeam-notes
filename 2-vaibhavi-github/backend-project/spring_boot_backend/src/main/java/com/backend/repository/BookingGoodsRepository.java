package com.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.backend.entities.BookingGoods;

import java.util.List;

public interface BookingGoodsRepository extends JpaRepository<BookingGoods, Long> {
    List<BookingGoods> findByBookingId(Long bookingId);
}

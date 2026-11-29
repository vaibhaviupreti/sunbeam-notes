// BookingServiceImpl.java
package com.backend.service.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.backend.dtos.BookingReqDTO;
import com.backend.dtos.BookingRespDTO;
import com.backend.entities.Booking;
import com.backend.repository.BookingRepository;
import com.backend.service.BookingService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final ModelMapper modelMapper;

    @Override
    public BookingRespDTO createBooking(BookingReqDTO dto) {
        Booking booking = modelMapper.map(dto, Booking.class);
        return modelMapper.map(bookingRepository.save(booking), BookingRespDTO.class);
    }

    @Override
    public List<BookingRespDTO> getAllBookings() {
        return bookingRepository.findAll()
                .stream()
                .map(b -> modelMapper.map(b, BookingRespDTO.class))
                .toList();
    }

    @Override
    public BookingRespDTO getBookingById(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        return modelMapper.map(booking, BookingRespDTO.class);
    }
}

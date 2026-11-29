package com.backend.service;

import java.util.List;
//import com.backend.dtos.ApiResponse;
import com.backend.dtos.BookingReqDTO;
import com.backend.dtos.BookingRespDTO;

public interface BookingService {
    BookingRespDTO createBooking(BookingReqDTO dto);
    List<BookingRespDTO> getAllBookings();
    BookingRespDTO getBookingById(Long bookingId);
//    ApiResponse cancelBooking(Long bookingId);
}

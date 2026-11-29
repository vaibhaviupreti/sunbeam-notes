package com.backend.dtos;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.backend.entities.BookingStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookingRespDTO {
    private Long id;
    private Long customerId;
    private Long serviceId;
    private Long pickupAddressId;
    private Long dropAddressId;
    private LocalDate moveDate;
    private BookingStatus status;
    private BigDecimal estimatedPrice;
}

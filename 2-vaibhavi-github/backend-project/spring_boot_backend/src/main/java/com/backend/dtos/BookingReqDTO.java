package com.backend.dtos;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookingReqDTO {
    private Long customerId;
    private Long serviceId;
    private Long pickupAddressId;
    private Long dropAddressId;
    private LocalDate moveDate;
    private BigDecimal estimatedPrice;
}

package com.backend.dtos;

import java.math.BigDecimal;

import com.backend.entities.PaymentMethod;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentReqDTO {
    private Long bookingId;
    private BigDecimal amount;
    private PaymentMethod paymentMethod;
}

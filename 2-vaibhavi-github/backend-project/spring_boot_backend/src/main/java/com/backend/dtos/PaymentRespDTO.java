package com.backend.dtos;

import java.math.BigDecimal;

import com.backend.entities.PaymentMethod;
import com.backend.entities.PaymentStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentRespDTO {
    private Long id;
    private Long bookingId;
    private BigDecimal amount;
    private PaymentMethod paymentMethod;
    private PaymentStatus paymentStatus;
    private String transactionRef;
}

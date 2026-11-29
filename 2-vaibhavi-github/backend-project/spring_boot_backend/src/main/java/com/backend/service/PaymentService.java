package com.backend.service;

import java.util.List;
//import com.backend.dtos.ApiResponse;
import com.backend.dtos.PaymentReqDTO;
import com.backend.dtos.PaymentRespDTO;

public interface PaymentService {
    PaymentRespDTO makePayment(PaymentReqDTO dto);
    List<PaymentRespDTO> getAllPayments();
    PaymentRespDTO getPaymentById(Long paymentId);
}

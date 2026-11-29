// PaymentServiceImpl.java
package com.backend.service.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.backend.dtos.PaymentReqDTO;
import com.backend.dtos.PaymentRespDTO;
import com.backend.entities.Payment;
import com.backend.repository.PaymentRepository;
import com.backend.service.PaymentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final ModelMapper modelMapper;

    @Override
    public PaymentRespDTO makePayment(PaymentReqDTO dto) {
        Payment payment = modelMapper.map(dto, Payment.class);
        return modelMapper.map(paymentRepository.save(payment), PaymentRespDTO.class);
    }

    @Override
    public List<PaymentRespDTO> getAllPayments() {
        return paymentRepository.findAll()
                .stream()
                .map(p -> modelMapper.map(p, PaymentRespDTO.class))
                .toList();
    }

	@Override
	public PaymentRespDTO getPaymentById(Long paymentId) {
		// TODO Auto-generated method stub
		return null;
	}
}

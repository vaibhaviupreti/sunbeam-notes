package com.backend.service.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.backend.dtos.GoodsBookingReqDTO;
import com.backend.dtos.GoodsBookingRespDTO;
import com.backend.entities.BookingGoods;
import com.backend.repository.BookingGoodsRepository;
import com.backend.service.GoodsService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class GoodsServiceImpl implements GoodsService {

    private final BookingGoodsRepository bookingGoodsRepository;
    private final ModelMapper modelMapper;

    @Override
    public GoodsBookingRespDTO addGoods(GoodsBookingReqDTO dto) {
        BookingGoods bookingGoods = modelMapper.map(dto, BookingGoods.class);
        BookingGoods saved = bookingGoodsRepository.save(bookingGoods);
        return modelMapper.map(saved, GoodsBookingRespDTO.class);
    }

    @Override
    public List<GoodsBookingRespDTO> getAllGoods() {
        return bookingGoodsRepository.findAll()
                .stream()
                .map(bg -> modelMapper.map(bg, GoodsBookingRespDTO.class))
                .toList();
    }

    @Override
    public GoodsBookingRespDTO getGoodsById(Long id) {
        BookingGoods bg = bookingGoodsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Goods not found"));
        return modelMapper.map(bg, GoodsBookingRespDTO.class);
    }
}

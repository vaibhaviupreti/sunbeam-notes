package com.backend.service.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.backend.dtos.GoodsMasterReqDTO;
import com.backend.dtos.GoodsMasterRespDTO;
import com.backend.entities.GoodsMaster;
import com.backend.repository.GoodsMasterRepository;
import com.backend.service.GoodsMasterService;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class GoodsMasterServiceImpl implements GoodsMasterService {

    private final GoodsMasterRepository goodsMasterRepository;
    private final ModelMapper modelMapper;

    @Override
    public GoodsMasterRespDTO addGoods(GoodsMasterReqDTO dto) {
        GoodsMaster goods = modelMapper.map(dto, GoodsMaster.class);
        GoodsMaster savedGoods = goodsMasterRepository.save(goods);
        return modelMapper.map(savedGoods, GoodsMasterRespDTO.class);
    }

    @Override
    public List<GoodsMasterRespDTO> getAllGoods() {
        return goodsMasterRepository.findAll()
                .stream()
                .map(g -> modelMapper.map(g, GoodsMasterRespDTO.class))
                .toList();
    }

    @Override
    public GoodsMasterRespDTO getGoodsById(Long goodsId) {
        GoodsMaster goods = goodsMasterRepository.findById(goodsId)
                .orElseThrow(() -> new RuntimeException("Invalid Goods ID"));
        return modelMapper.map(goods, GoodsMasterRespDTO.class);
    }
}

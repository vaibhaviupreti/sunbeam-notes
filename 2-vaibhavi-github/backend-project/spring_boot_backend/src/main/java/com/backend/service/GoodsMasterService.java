package com.backend.service;

import java.util.List;

import com.backend.dtos.GoodsMasterReqDTO;
import com.backend.dtos.GoodsMasterRespDTO;

public interface GoodsMasterService {

    GoodsMasterRespDTO addGoods(GoodsMasterReqDTO dto);

    List<GoodsMasterRespDTO> getAllGoods();

    GoodsMasterRespDTO getGoodsById(Long goodsId);
}

package com.backend.service;

import java.util.List;
//import com.backend.dtos.ApiResponse;
import com.backend.dtos.GoodsBookingReqDTO;
import com.backend.dtos.GoodsBookingRespDTO;
//import com.backend.dtos.GoodsReqDTO;
//import com.backend.dtos.GoodsRespDTO;

public interface GoodsService {
    GoodsBookingRespDTO addGoods(GoodsBookingReqDTO dto);
    List<GoodsBookingRespDTO> getAllGoods();
    GoodsBookingRespDTO getGoodsById(Long goodsId);
//    ApiResponse updateGoods(Long goodsId, GoodsReqDTO dto);
}

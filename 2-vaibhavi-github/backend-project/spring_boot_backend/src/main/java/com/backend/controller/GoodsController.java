package com.backend.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.backend.dtos.GoodsBookingReqDTO;
import com.backend.dtos.GoodsBookingRespDTO;
//import com.backend.dtos.GoodsReqDTO;
//import com.backend.dtos.GoodsRespDTO;
import com.backend.service.GoodsService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/goods")
@RequiredArgsConstructor
public class GoodsController {

    private final GoodsService goodsService;

    @PostMapping
    public ResponseEntity<?> addGoods(@RequestBody GoodsBookingReqDTO dto) {
        return ResponseEntity.ok(goodsService.addGoods(dto));
    }

    @GetMapping
    public ResponseEntity<List<GoodsBookingRespDTO>> getAllGoods() {
        return ResponseEntity.ok(goodsService.getAllGoods());
    }
}

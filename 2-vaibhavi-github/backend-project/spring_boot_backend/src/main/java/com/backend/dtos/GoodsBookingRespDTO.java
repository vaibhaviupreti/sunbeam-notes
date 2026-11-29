package com.backend.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GoodsBookingRespDTO {
    private Long id;
    private Long bookingId;
    private Long goodsId;
    private Integer quantity;
}

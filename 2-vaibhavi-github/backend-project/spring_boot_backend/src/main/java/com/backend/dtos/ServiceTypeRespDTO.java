package com.backend.dtos;

import java.math.BigDecimal;
import com.backend.entities.ServiceCategory;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ServiceTypeRespDTO {
    private Long id;
    private String name;
    private ServiceCategory category;
    private BigDecimal basePrice;
    private boolean active;
}

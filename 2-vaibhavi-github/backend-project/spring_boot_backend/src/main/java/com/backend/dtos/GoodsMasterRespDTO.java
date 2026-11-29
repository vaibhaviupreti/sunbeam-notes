package com.backend.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GoodsMasterRespDTO {

    private Long id;
    private String name;
    private String category;
    private boolean active;
}

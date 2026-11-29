package com.backend.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GoodsMasterReqDTO {

    private String name;
    private String category;
    private boolean active;
}

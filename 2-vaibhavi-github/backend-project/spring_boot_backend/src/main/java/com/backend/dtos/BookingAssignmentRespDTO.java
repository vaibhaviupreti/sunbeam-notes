package com.backend.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookingAssignmentRespDTO {
    private Long id;
    private Long bookingId;
    private Long staffId;
    private Long vehicleId;
}

package com.backend.dtos;


import com.backend.entities.TrainerExpertise;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class TrainerDTO {
    private Long id;
    private String name;
    private String email;
    private TrainerExpertise expertise;
    private int experience;
    private String location;
}


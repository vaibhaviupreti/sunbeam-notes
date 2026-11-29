package com.backend.entities;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "trainer")
@NoArgsConstructor
@Getter
@Setter
@ToString(exclude = "courses")
public class Trainer {

    @Id
    @Column(name = "trainer_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,name="expertise")
    private TrainerExpertise expertise;

    @Column(nullable = false)
    private int experience;

    @Column(nullable = false)
    private String location;

    @Column(nullable = false)
    private LocalDate registeredDate;

    @OneToMany(mappedBy = "trainer", cascade = CascadeType.ALL)
    private List<Course> courses = new ArrayList<>();
}






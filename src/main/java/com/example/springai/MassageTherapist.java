package com.example.springai;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "massage_therapist")
public class MassageTherapist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(length = 4000)
    private String description;

    private String specialties; // e.g., "Deep tissue, Sports"
}

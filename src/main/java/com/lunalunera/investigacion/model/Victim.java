package com.lunalunera.investigacion.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "victims")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Victim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 120)
    @Column(nullable = false, length = 120)
    private String nombre;

    @Min(0)
    @Max(120)
    private Integer edad;

    @PastOrPresent
    private LocalDate fechaHallazgo;

    @Size(max = 400)
    @Column(length = 400)
    private String observaciones;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "case_id", nullable = false)
    private CaseFile caso;
}
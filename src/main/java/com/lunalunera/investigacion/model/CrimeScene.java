package com.lunalunera.investigacion.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "crime_scenes")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class CrimeScene {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 160)
    @Column(nullable = false, length = 160)
    private String direccion;

    @Size(max = 120)
    @Column(length = 120)
    private String ciudad;

    @Size(max = 500)
    @Column(length = 500)
    private String descripcion;

    @OneToMany(mappedBy = "escena", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Evidence> evidencias = new ArrayList<>();
}
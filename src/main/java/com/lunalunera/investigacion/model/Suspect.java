package com.lunalunera.investigacion.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "suspects")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Suspect {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 120)
    @Column(nullable = false, length = 120)
    private String nombre;

    @Size(max = 500)
    @Column(length = 500)
    private String antecedentes;

    @ManyToMany(mappedBy = "sospechosos")
    @Builder.Default
    private List<CaseFile> casos = new ArrayList<>();
}
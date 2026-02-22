package com.lunalunera.investigacion.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "detectives")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Detective {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 120)
    @Column(nullable = false, length = 120)
    private String nombre;

    @Size(max = 120)
    @Column(length = 120)
    private String rango;

    @OneToMany(mappedBy = "detective", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<CaseFile> casos = new ArrayList<>();
}
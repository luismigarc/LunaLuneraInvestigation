package com.lunalunera.investigacion.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "case_files")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class CaseFile {

    public enum EstadoCaso { ABIERTO, EN_PROCESO, CERRADO }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 140)
    @Column(nullable = false, length = 140)
    private String titulo;

    @Size(max = 600)
    @Column(length = 600)
    private String descripcion;

    @Column(nullable = false)
    private LocalDate fechaApertura;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoCaso estado;

    // Many casos -> 1 detective
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "detective_id")
    private Detective detective;

    // 1 caso -> muchas victimas
    @OneToMany(mappedBy = "caso", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Victim> victimas = new ArrayList<>();

    // 1 caso -> muchas evidencias
    @OneToMany(mappedBy = "caso", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Evidence> evidencias = new ArrayList<>();

    // 1 caso -> sospechosos
    @ManyToMany
    @JoinTable(
            name = "case_suspects",
            joinColumns = @JoinColumn(name = "case_id"),
            inverseJoinColumns = @JoinColumn(name = "suspect_id")
    )
    @Builder.Default
    private List<Suspect> sospechosos = new ArrayList<>();

    // 1 caso -> notas
    @OneToMany(mappedBy = "caso", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Note> notas = new ArrayList<>();
}
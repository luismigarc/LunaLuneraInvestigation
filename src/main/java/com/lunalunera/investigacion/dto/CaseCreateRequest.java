package com.lunalunera.investigacion.dto;

import com.lunalunera.investigacion.model.CaseFile;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class CaseCreateRequest {

    @NotBlank
    @Size(max = 140)
    private String titulo;

    @Size(max = 600)
    private String descripcion;

    @NotNull
    private LocalDate fechaApertura;

    @NotNull
    private CaseFile.EstadoCaso estado;

    // opcional: asignar detective
    private Long detectiveId;
}
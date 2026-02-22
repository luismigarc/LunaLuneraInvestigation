package com.lunalunera.investigacion.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class VictimCreateRequest {

    @NotBlank
    @Size(max = 120)
    private String nombre;

    @Min(0) @Max(120)
    private Integer edad;

    @PastOrPresent
    private LocalDate fechaHallazgo;

    @Size(max = 400)
    private String observaciones;

    @NotNull
    private Long caseId;
}
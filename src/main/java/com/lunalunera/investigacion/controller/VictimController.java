package com.lunalunera.investigacion.controller;

import com.lunalunera.investigacion.dto.VictimCreateRequest;
import com.lunalunera.investigacion.model.Victim;
import com.lunalunera.investigacion.service.VictimService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/victims")
@RequiredArgsConstructor
public class VictimController {

    private final VictimService service;

    @GetMapping
    public List<Victim> listar() {
        return service.listar();
    }

    @GetMapping("/by-case/{caseId}")
    public List<Victim> listarPorCaso(@PathVariable Long caseId) {
        return service.listarPorCaso(caseId);
    }

    @GetMapping("/{id}")
    public Victim buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    public Victim crear(@RequestBody @Valid VictimCreateRequest req) {
        return service.crear(req);
    }

    @PutMapping("/{id}")
    public Victim actualizar(@PathVariable Long id, @RequestBody @Valid VictimCreateRequest req) {
        return service.actualizar(id, req);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
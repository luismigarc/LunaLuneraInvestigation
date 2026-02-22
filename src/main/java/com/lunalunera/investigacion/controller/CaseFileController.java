package com.lunalunera.investigacion.controller;

import com.lunalunera.investigacion.dto.CaseCreateRequest;
import com.lunalunera.investigacion.model.CaseFile;
import com.lunalunera.investigacion.service.CaseFileService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cases")
@RequiredArgsConstructor
public class CaseFileController {

    private final CaseFileService service;

    @GetMapping
    public List<CaseFile> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public CaseFile buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    public CaseFile crear(@RequestBody @Valid CaseCreateRequest req) {
        return service.crear(req);
    }

    @PutMapping("/{id}")
    public CaseFile actualizar(@PathVariable Long id, @RequestBody @Valid CaseCreateRequest req) {
        return service.actualizar(id, req);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
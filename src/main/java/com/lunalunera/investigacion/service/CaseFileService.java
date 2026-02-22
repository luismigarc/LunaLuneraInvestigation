package com.lunalunera.investigacion.service;

import com.lunalunera.investigacion.dto.CaseCreateRequest;
import com.lunalunera.investigacion.exception.NotFoundException;
import com.lunalunera.investigacion.model.CaseFile;
import com.lunalunera.investigacion.model.Detective;
import com.lunalunera.investigacion.repository.CaseFileRepository;
import com.lunalunera.investigacion.repository.DetectiveRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CaseFileService {

    private final CaseFileRepository caseRepo;
    private final DetectiveRepository detectiveRepo;

    public List<CaseFile> listar() {
        return caseRepo.findAll();
    }

    public CaseFile buscar(Long id) {
        return caseRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Caso no encontrado: " + id));
    }

    public CaseFile crear(CaseCreateRequest req) {
        Detective detective = null;
        if (req.getDetectiveId() != null) {
            detective = detectiveRepo.findById(req.getDetectiveId())
                    .orElseThrow(() -> new NotFoundException("Detective no encontrado: " + req.getDetectiveId()));
        }

        CaseFile caso = CaseFile.builder()
                .titulo(req.getTitulo())
                .descripcion(req.getDescripcion())
                .fechaApertura(req.getFechaApertura())
                .estado(req.getEstado())
                .detective(detective)
                .build();

        return caseRepo.save(caso);
    }

    public CaseFile actualizar(Long id, CaseCreateRequest req) {
        CaseFile caso = buscar(id);

        caso.setTitulo(req.getTitulo());
        caso.setDescripcion(req.getDescripcion());
        caso.setFechaApertura(req.getFechaApertura());
        caso.setEstado(req.getEstado());

        if (req.getDetectiveId() != null) {
            Detective detective = detectiveRepo.findById(req.getDetectiveId())
                    .orElseThrow(() -> new NotFoundException("Detective no encontrado: " + req.getDetectiveId()));
            caso.setDetective(detective);
        } else {
            caso.setDetective(null);
        }

        return caseRepo.save(caso);
    }

    public void eliminar(Long id) {
        CaseFile caso = buscar(id);
        caseRepo.delete(caso);
    }
}
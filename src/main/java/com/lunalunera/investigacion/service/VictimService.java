package com.lunalunera.investigacion.service;

import com.lunalunera.investigacion.dto.VictimCreateRequest;
import com.lunalunera.investigacion.exception.NotFoundException;
import com.lunalunera.investigacion.model.CaseFile;
import com.lunalunera.investigacion.model.Victim;
import com.lunalunera.investigacion.repository.CaseFileRepository;
import com.lunalunera.investigacion.repository.VictimRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VictimService {

    private final VictimRepository victimRepo;
    private final CaseFileRepository caseRepo;

    public List<Victim> listar() {
        return victimRepo.findAll();
    }

    public List<Victim> listarPorCaso(Long caseId) {
        return victimRepo.findByCasoId(caseId);
    }

    public Victim buscar(Long id) {
        return victimRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Víctima no encontrada: " + id));
    }

    public Victim crear(VictimCreateRequest req) {
        CaseFile caso = caseRepo.findById(req.getCaseId())
                .orElseThrow(() -> new NotFoundException("Caso no encontrado: " + req.getCaseId()));

        Victim victim = Victim.builder()
                .nombre(req.getNombre())
                .edad(req.getEdad())
                .fechaHallazgo(req.getFechaHallazgo())
                .observaciones(req.getObservaciones())
                .caso(caso)
                .build();

        return victimRepo.save(victim);
    }

    public Victim actualizar(Long id, VictimCreateRequest req) {
        Victim victim = buscar(id);

        CaseFile caso = caseRepo.findById(req.getCaseId())
                .orElseThrow(() -> new NotFoundException("Caso no encontrado: " + req.getCaseId()));

        victim.setNombre(req.getNombre());
        victim.setEdad(req.getEdad());
        victim.setFechaHallazgo(req.getFechaHallazgo());
        victim.setObservaciones(req.getObservaciones());
        victim.setCaso(caso);

        return victimRepo.save(victim);
    }

    public void eliminar(Long id) {
        Victim victim = buscar(id);
        victimRepo.delete(victim);
    }
}
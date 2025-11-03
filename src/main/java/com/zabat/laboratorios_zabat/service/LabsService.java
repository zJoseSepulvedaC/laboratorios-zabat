package com.zabat.laboratorios_zabat.service;

import com.zabat.laboratorios_zabat.entity.Laboratorio;
import com.zabat.laboratorios_zabat.entity.OrdenAnalisis;
import com.zabat.laboratorios_zabat.repository.LaboratorioRepository;
import com.zabat.laboratorios_zabat.repository.OrdenAnalisisRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class LabsService {
    private final LaboratorioRepository labRepo;
    private final OrdenAnalisisRepository ordenRepo;

    public LabsService(LaboratorioRepository labRepo, OrdenAnalisisRepository ordenRepo) {
        this.labRepo = labRepo;
        this.ordenRepo = ordenRepo;
    }

    // --- Laboratorios ---
    public Laboratorio crearLab(Laboratorio l) { return labRepo.save(l); }
    public List<Laboratorio> listarLabs() { return labRepo.findAll(); }
    public Laboratorio obtenerLab(Long id) { return labRepo.findById(id).orElseThrow(); }
    public Laboratorio actualizarLab(Long id, Laboratorio l) {
        Laboratorio db = obtenerLab(id);
        db.setNombre(l.getNombre());
        db.setDireccion(l.getDireccion());
        db.setTelefono(l.getTelefono());
        db.setEspecialidades(l.getEspecialidades());
        return db;
    }
    public void borrarLab(Long id) { labRepo.deleteById(id); }

    // --- Órdenes ---
    public OrdenAnalisis crearOrden(OrdenAnalisis oa) { return ordenRepo.save(oa); }
    public List<OrdenAnalisis> listarOrdenes() { return ordenRepo.findAll(); }
    public OrdenAnalisis obtenerOrden(Long id) { return ordenRepo.findById(id).orElseThrow(); }
    public List<OrdenAnalisis> ordenesPorUsuario(Long usuarioId) { return ordenRepo.findByUsuarioId(usuarioId); }
    public List<OrdenAnalisis> ordenesPorLab(Long labId) { return ordenRepo.findByLaboratorio_Id(labId); }
    public OrdenAnalisis actualizarOrden(Long id, OrdenAnalisis o) {
        OrdenAnalisis db = obtenerOrden(id);
        db.setLaboratorio(o.getLaboratorio());
        db.setUsuarioId(o.getUsuarioId());
        db.setTipoAnalisis(o.getTipoAnalisis());
        db.setEstado(o.getEstado());
        return db;
    }
    public void borrarOrden(Long id) { ordenRepo.deleteById(id); }
}

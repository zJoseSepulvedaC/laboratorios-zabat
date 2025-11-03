package com.zabat.laboratorios_zabat.controller;

import com.zabat.laboratorios_zabat.entity.Laboratorio;
import com.zabat.laboratorios_zabat.entity.OrdenAnalisis;
import com.zabat.laboratorios_zabat.service.LabsService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class LabsController {
    private final LabsService service;
    public LabsController(LabsService service) { this.service = service; }

    // --- Laboratorios ---
    @GetMapping("/laboratorios")
    public List<Laboratorio> getLabs() { return service.listarLabs(); }

    @PostMapping("/laboratorios")
    @ResponseStatus(HttpStatus.CREATED)
    public Laboratorio crearLab(@RequestBody @Valid Laboratorio l) { return service.crearLab(l); }

    @GetMapping("/laboratorios/{id}")
    public Laboratorio getLab(@PathVariable Long id) { return service.obtenerLab(id); }

    @PutMapping("/laboratorios/{id}")
    public Laboratorio actualizarLab(@PathVariable Long id, @RequestBody @Valid Laboratorio l) {
        return service.actualizarLab(id, l);
    }

    @DeleteMapping("/laboratorios/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void borrarLab(@PathVariable Long id) { service.borrarLab(id); }

    // --- Órdenes ---
    @GetMapping("/ordenes")
    public List<OrdenAnalisis> getOrdenes() { return service.listarOrdenes(); }

    @PostMapping("/ordenes")
    @ResponseStatus(HttpStatus.CREATED)
    public OrdenAnalisis crearOrden(@RequestBody @Valid OrdenAnalisis o) { return service.crearOrden(o); }

    @GetMapping("/ordenes/{id}")
    public OrdenAnalisis getOrden(@PathVariable Long id) { return service.obtenerOrden(id); }

    @PutMapping("/ordenes/{id}")
    public OrdenAnalisis actualizarOrden(@PathVariable Long id, @RequestBody @Valid OrdenAnalisis o) {
        return service.actualizarOrden(id, o);
    }

    @DeleteMapping("/ordenes/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void borrarOrden(@PathVariable Long id) { service.borrarOrden(id); }

    @GetMapping("/usuarios/{usuarioId}/ordenes")
    public List<OrdenAnalisis> ordenesPorUsuario(@PathVariable Long usuarioId) {
        return service.ordenesPorUsuario(usuarioId);
    }

    @GetMapping("/laboratorios/{labId}/ordenes")
    public List<OrdenAnalisis> ordenesPorLab(@PathVariable Long labId) {
        return service.ordenesPorLab(labId);
    }
}

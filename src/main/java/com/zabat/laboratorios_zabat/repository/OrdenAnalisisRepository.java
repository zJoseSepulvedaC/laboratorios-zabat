package com.zabat.laboratorios_zabat.repository;

import com.zabat.laboratorios_zabat.entity.OrdenAnalisis;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrdenAnalisisRepository extends JpaRepository<OrdenAnalisis, Long> {
    List<OrdenAnalisis> findByUsuarioId(Long usuarioId);
    List<OrdenAnalisis> findByLaboratorio_Id(Long laboratorioId);
}

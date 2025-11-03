package com.zabat.laboratorios_zabat.controller;

import com.zabat.laboratorios_zabat.repository.LaboratorioRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/diag")
public class DiagController {

    private final JdbcTemplate jdbc;
    private final LaboratorioRepository labRepo;

    public DiagController(JdbcTemplate jdbc, LaboratorioRepository labRepo) {
        this.jdbc = jdbc;
        this.labRepo = labRepo;
    }

    @GetMapping("/db")
    public Map<String, Object> db() {
        return jdbc.queryForMap(
            "select " +
            " sys_context('USERENV','SESSION_USER') as session_user," +
            " sys_context('USERENV','CURRENT_SCHEMA') as current_schema," +
            " sys_context('USERENV','DB_NAME') as db_name," +
            " sys_context('USERENV','CON_NAME') as con_name," +
            " sys_context('USERENV','SERVICE_NAME') as service_name " +
            "from dual"
        );
    }

    @GetMapping("/labs/count")
    public Map<String, Object> labsCountJpa() {
        return Map.of("countJpa", labRepo.count());
    }

    @GetMapping("/labs/count-sql")
    public Map<String, Object> labsCountSql() {
        Long c = jdbc.queryForObject("select count(*) from ADMIN.LABORATORIO", Long.class);
        return Map.of("countSql", c);
    }
}

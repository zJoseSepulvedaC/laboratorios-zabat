package com.zabat.laboratorios_zabat.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "ORDEN_ANALISIS", schema = "ADMIN")
@Getter @Setter
public class OrdenAnalisis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "LABORATORIO_ID", nullable = false)
    private Laboratorio laboratorio;

    @NotNull
    @Column(name = "USUARIO_ID", nullable = false)
    private Long usuarioId;

    @NotBlank
    @Column(name = "TIPO_ANALISIS", nullable = false)
    private String tipoAnalisis;

    @Column(name = "FECHA_SOLICITUD")
    private LocalDate fechaSolicitud = LocalDate.now();

    @Enumerated(EnumType.STRING)
    @Column(name = "ESTADO")
    private EstadoOrden estado = EstadoOrden.PENDIENTE;

    public enum EstadoOrden {
        PENDIENTE, EN_PROCESO, COMPLETADA, CANCELADA
    }
}

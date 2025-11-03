package com.zabat.laboratorios_zabat.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "LABORATORIO", schema = "ADMIN")
@Getter @Setter
public class Laboratorio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @NotBlank
    @Size(max = 120)
    @Column(name = "NOMBRE")
    private String nombre;

    @Size(max = 255)
    @Column(name = "DIRECCION")
    private String direccion;

    @Size(max = 30)
    @Column(name = "TELEFONO")
    private String telefono;

    @Size(max = 255)
    @Column(name = "ESPECIALIDADES")
    private String especialidades;
}

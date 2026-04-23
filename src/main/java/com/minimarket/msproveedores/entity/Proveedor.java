package com.minimarket.msproveedores.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "proveedores")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Proveedor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 11, unique = true)
    private String ruc; // Identificador tributario en Perú

    @Column(nullable = false, length = 100)
    private String razonSocial;

    @Column(length = 50)
    private String contacto; // Nombre del vendedor o representante

    @Column(length = 15)
    private String telefono;
}
package com.pruebaTecnica.todoCode.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
@Entity
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long codigoProducto;
    private String nombre;
    private String marca;
    private Double precio;
    private Double cantidadDisponible;

}

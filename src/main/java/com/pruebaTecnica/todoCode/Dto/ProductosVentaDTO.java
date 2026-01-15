package com.pruebaTecnica.todoCode.Dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor

public class ProductosVentaDTO {
    private Long codigoProducto;
    private String nombre;
    private Long codigoVenta;

}

package com.pruebaTecnica.todoCode.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VentasDiariasDTO {
    private Double montoTotal;
    private int cantidadVentas;
}
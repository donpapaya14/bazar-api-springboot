package com.pruebaTecnica.todoCode.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data // Genera getters, setters, toString, etc.
@AllArgsConstructor // Constructor con todos los argumentos
@NoArgsConstructor  // Constructor vacío
public class MayorVentaDTO {

    private Long codigoVenta;
    private Double total;
    private int cantidadProductos; // Calcularemos esto: listaProductos.size()
    private String nombreCliente;
    private String apellidoCliente;
}
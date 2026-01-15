package com.pruebaTecnica.todoCode.Service;

import com.pruebaTecnica.todoCode.Dto.MayorVentaDTO;
import com.pruebaTecnica.todoCode.Dto.VentasDiariasDTO;
import com.pruebaTecnica.todoCode.Model.Producto;
import com.pruebaTecnica.todoCode.Model.Venta;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

public interface IVentaService {
    // 1. Crear
    public void saveVenta(Venta venta);

    // 2. Leer (Todos)
    public List<Venta> getVentas();

    // 3. Leer (Uno por ID)
    public Venta findVenta(Long id);

    // 4. Borrar
    public void deleteVenta(Long id);

    // 5. Editar
    public void editVenta(Venta venta);

    //OBTENER LA LISTA DE PRODUCTOS DE UNA DETERMINADA VENTA
    public List<Producto> listProductosVenta(Long codigo_venta);

    //6 . SUMAR LA COMPRA Y OBTENER VENTAS TOTALES DE UN DIA
    // En IVentaService.java
    // En IVentaService.java
    public VentasDiariasDTO sumarCompraVentasTotales(LocalDate fechaVenta);

    // Requerimiento 7: Mayor Venta
    MayorVentaDTO getMayorVenta();
}

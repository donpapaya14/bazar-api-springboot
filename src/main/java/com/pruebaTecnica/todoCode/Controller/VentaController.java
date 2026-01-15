package com.pruebaTecnica.todoCode.Controller;

import com.pruebaTecnica.todoCode.Dto.MayorVentaDTO;
import com.pruebaTecnica.todoCode.Dto.VentasDiariasDTO;
import com.pruebaTecnica.todoCode.Model.Producto;
import com.pruebaTecnica.todoCode.Model.Venta;
import com.pruebaTecnica.todoCode.Service.IVentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/ventas")
public class VentaController {

    @Autowired
    IVentaService ventaService;

    @PostMapping("/crear")
    public String crearVenta(@RequestBody Venta venta) {
        ventaService.saveVenta(venta);
        return "Venta creado correctamente";
    }

    @GetMapping("/traer")
    public List<Venta> traerVenta() {
        return ventaService.getVentas();
    }

    @DeleteMapping("/borrar/{id}")
    public String borrarVenta(@PathVariable Long id) {
        ventaService.deleteVenta(id);
        return "Venta eliminada";
    }

    @PutMapping("/editar")
    public Venta editarVenta(@RequestBody Venta venta) {
        ventaService.editVenta(venta);
        return ventaService.findVenta(venta.getCodigoVenta());
    }
    @GetMapping("/productos/{codigo_venta}")
    public List<Producto> listProductosVenta (@PathVariable Long codigo_venta) {
        return ventaService.listProductosVenta(codigo_venta);

    }
    // -----------------------------------------------------------
    // REQUERIMIENTO 6: Reporte de ventas de un día (Monto total y Cantidad)
    // URL: localhost:8080/ventas/2026-01-14
    // -----------------------------------------------------------
    @GetMapping("/{fecha_venta}")
    public VentasDiariasDTO obtenerReporteDiario(@PathVariable LocalDate fecha_venta) {
        return ventaService.sumarCompraVentasTotales(fecha_venta);
    }

    // -----------------------------------------------------------
    // REQUERIMIENTO 7: Obtener la venta con el monto más alto (DTO)
    // URL: localhost:8080/ventas/mayor_venta
    // -----------------------------------------------------------
    @GetMapping("/mayor_venta")
    public MayorVentaDTO obtenerMayorVenta() {
        return ventaService.getMayorVenta();
    }
}
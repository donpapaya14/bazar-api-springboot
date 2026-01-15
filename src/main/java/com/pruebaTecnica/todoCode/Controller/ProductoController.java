package com.pruebaTecnica.todoCode.Controller;

import com.pruebaTecnica.todoCode.Model.Producto;
import com.pruebaTecnica.todoCode.Service.IProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/productos")

public class ProductoController {
    @Autowired
    IProductoService productoService;

    @PostMapping("/crear")
    public String crearProducto(@RequestBody Producto producto) {
        productoService.saveProducto(producto);
        return "producto creado correctamente";
    }

    @GetMapping("/traer")
    public List<Producto> traerProducto() {
        return productoService.getProducto();
    }
    @GetMapping("/faltaStock")
    public List<Producto> findByCantidadDisponibleLessThan() {
        return productoService.comprobarCantidadProducto();

    }

    @DeleteMapping("/borrar/{id}")
    public String borrarProducto(@PathVariable Long id) {
        productoService.deleteProducto(id);
        return "Producto eliminado";
    }

    @PutMapping("/editar")
    public Producto editarDuenio(@RequestBody Producto producto) {
        productoService.editProducto(producto);
        return productoService.findProducto(producto.getCodigoProducto());
    }
}
package com.pruebaTecnica.todoCode.Service;

import com.pruebaTecnica.todoCode.Model.Producto;
import com.pruebaTecnica.todoCode.Repository.IProductoRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@Slf4j
public class ProductoService implements IProductoService{
    @Autowired
    IProductoRepository productoRepository;

    @Override
    public void saveProducto(Producto producto) {
        productoRepository.save(producto);

    }

    @Override
    public List<Producto> comprobarCantidadProducto() {
        return productoRepository.findByCantidadDisponibleLessThan(5.0);


    }

    @Override
    public List<Producto> getProducto() {
        return productoRepository.findAll();
    }

    @Override
    public Producto findProducto(Long id) {
        return productoRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteProducto(Long id) {
        productoRepository.deleteById(id);

    }

    @Override
    public void editProducto(Producto producto) {
        this.saveProducto(producto);

    }
}

package com.pruebaTecnica.todoCode.Repository;

import com.pruebaTecnica.todoCode.Model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IProductoRepository extends JpaRepository<Producto, Long> {
    List<Producto> findByCantidadDisponibleLessThan(Double cantidad);

}

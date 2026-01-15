package com.pruebaTecnica.todoCode.Service;


import com.pruebaTecnica.todoCode.Model.Producto;

import java.util.List;

public interface IProductoService {
    // 1. Crear
    public void saveProducto(Producto producto);
    //COMPROBAR SI MENOS DE 5
    List<Producto> comprobarCantidadProducto();

    // 2. Leer (Todos)
    public List<Producto> getProducto();

    // 3. Leer (Uno por ID)
    public Producto findProducto(Long id);

    // 4. Borrar
    public void deleteProducto(Long id);

    // 5. Editar
    public void editProducto(Producto producto);
}

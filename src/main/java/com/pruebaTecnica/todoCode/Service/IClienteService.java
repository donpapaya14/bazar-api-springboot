package com.pruebaTecnica.todoCode.Service;

import com.pruebaTecnica.todoCode.Model.Cliente;

import java.util.List;

public interface IClienteService {

    // 1. Crear
    public void saveCliente(Cliente cliente);

    // 2. Leer (Todos)
    public List<Cliente> getClientes();

    // 3. Leer (Uno por ID)
    public Cliente findCliente(Long id);

    // 4. Borrar
    public void deleteCliente(Long id);

    // 5. Editar
    public void editCliente(Cliente cliente);
}


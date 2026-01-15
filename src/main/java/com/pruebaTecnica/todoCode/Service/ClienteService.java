package com.pruebaTecnica.todoCode.Service;

import com.pruebaTecnica.todoCode.Model.Cliente;
import com.pruebaTecnica.todoCode.Repository.IClienteRepository;
import jakarta.persistence.Id;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService implements IClienteService {

    @Autowired
    private IClienteRepository clienteRepository;

    @Override //CREAR CLIENTE NUEVO
    public void saveCliente(Cliente cliente) {
        clienteRepository.save(cliente);

    }

    @Override //LEER TODOS LOS CLIENTES
    public List<Cliente> getClientes() {
        return clienteRepository.findAll();
    }

    @Override
    public Cliente findCliente(Long id) {
        return clienteRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteCliente(Long id) {
        clienteRepository.deleteById(id);

    }

    @Override
    public void editCliente(Cliente cliente) {
        this.saveCliente(cliente);
    }
}

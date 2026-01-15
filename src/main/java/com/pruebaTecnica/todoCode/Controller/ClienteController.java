package com.pruebaTecnica.todoCode.Controller;

import com.pruebaTecnica.todoCode.Model.Cliente;
import com.pruebaTecnica.todoCode.Service.ClienteService;
import com.pruebaTecnica.todoCode.Service.IClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {
    @Autowired
    IClienteService clienteService;

    @PostMapping("/crear")
    public String crearCliente(@RequestBody Cliente cliente) {
        clienteService.saveCliente(cliente);
        return "Cliente creado correctamente";
    }

    @GetMapping("/traer")
    public List<Cliente> traerClientes() {
        return clienteService.getClientes();
    }

    @DeleteMapping("/borrar/{id}")
    public String borrarCliente(@PathVariable Long id) {
        clienteService.deleteCliente(id);
        return "cliente eliminado";
    }

    @PutMapping("/editar")
    public Cliente editarCliente(@RequestBody Cliente cliente) {
        clienteService.editCliente(cliente);
        return clienteService.findCliente(cliente.getIdCliente());


    }
}

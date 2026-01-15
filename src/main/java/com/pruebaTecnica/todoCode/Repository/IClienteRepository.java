package com.pruebaTecnica.todoCode.Repository;

import com.pruebaTecnica.todoCode.Model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IClienteRepository extends JpaRepository<Cliente, Long> {
}

package com.pruebaTecnica.todoCode.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;
@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
@Entity
public class Venta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long codigoVenta;
    private LocalDate fechaVenta;
    private Double total;

    @ManyToMany
    @JoinTable(
            name = "venta_productos",
            joinColumns = @JoinColumn(name = "fk_venta"),
            inverseJoinColumns = @JoinColumn(name = "fk_producto")
    )
    private List<Producto> listaProductos;

    // 2. RELACIÓN CON CLIENTE
    // Usamos ManyToOne: Muchas ventas -> Un cliente.
    // Esta clase (Venta) tendrá la columna 'id_cliente'.
    // Al ser la dueña, NO LLEVA mappedBy.
    @ManyToOne
    @JoinColumn(name = "id_cliente") // Nombre de la columna en SQL
    private Cliente unCliente;
}


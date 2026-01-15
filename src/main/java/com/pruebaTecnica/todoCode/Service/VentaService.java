package com.pruebaTecnica.todoCode.Service;


import com.pruebaTecnica.todoCode.Dto.MayorVentaDTO;
import com.pruebaTecnica.todoCode.Dto.VentasDiariasDTO;
import com.pruebaTecnica.todoCode.Model.Producto;
import com.pruebaTecnica.todoCode.Model.Venta;
import com.pruebaTecnica.todoCode.Repository.IProductoRepository;
import com.pruebaTecnica.todoCode.Repository.IVentaRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

    @Service
    @Slf4j
    public class VentaService implements IVentaService {
        @Autowired
        private IVentaRepository ventaRepository;

        @Autowired
        private IProductoRepository productoRepository;


        @Override
        @Transactional // ⚠️ Vital: Si falla el stock, la venta se cancela (Rollback)
        public void saveVenta(Venta venta) {
            log.info("🛒 Procesando nueva venta...");

            // --- LÓGICA BONUS: CONTROL DE STOCK ---
            List<Producto> productosVendidos = venta.getListaProductos();
            Double totalCalculado = 0.0;

            for (Producto p : productosVendidos) {
                // 1. Buscamos el producto real en la BD para ver su stock actual
                Producto productoEnBD = productoRepository.findById(p.getCodigoProducto()).orElse(null);

                if (productoEnBD != null) {
                    // 2. Validación: ¿Hay stock suficiente?
                    // (Asumimos que cada elemento de la lista es 1 unidad vendida)
                    if (productoEnBD.getCantidadDisponible() < 1) {
                        log.error("❌ Stock insuficiente para: " + productoEnBD.getNombre());
                        throw new RuntimeException("No hay stock suficiente para el producto: " + productoEnBD.getNombre());
                    }

                    // 3. Descontar Stock
                    // Restamos 1 unidad (o la cantidad que sea lógica en tu modelo)
                    productoEnBD.setCantidadDisponible(productoEnBD.getCantidadDisponible() - 1);

                    // 4. Actualizamos el producto en la BD con el nuevo stock
                    productoRepository.save(productoEnBD);

                    // (Opcional) Sumar al total de la venta automáticamente
                    totalCalculado += productoEnBD.getPrecio();
                }
            }

            // Asignamos el total calculado (si quieres automatizarlo también)
            // Si ya viene calculado desde el front, puedes quitar esta línea
            venta.setTotal(totalCalculado);

            // --- FIN LÓGICA BONUS ---

            // Finalmente guardamos la venta
            ventaRepository.save(venta);
            log.info("✅ Venta registrada y stock actualizado con éxito.");
        }

        @Override
        public List<Venta> getVentas() {
            return ventaRepository.findAll();
        }

        @Override
        public Venta findVenta(Long id) {
            return ventaRepository.findById(id).orElse(null);
        }

        @Override
        public void deleteVenta(Long id) {
            ventaRepository.deleteById(id);

        }

        @Override
        public void editVenta(Venta venta) {
            this.saveVenta(venta);

        }


        @Override
        public List<Producto> listProductosVenta(Long codigo_venta) {
            Venta venta = this.findVenta(codigo_venta);
            if (venta != null) {
                return venta.getListaProductos();
            }
            return null;
        }
        // Requerimiento 6: Reporte Diario (CORREGIDO)
        @Override
        public VentasDiariasDTO sumarCompraVentasTotales(LocalDate fechaVenta) {
            log.info("📊 Calculando reporte para: " + fechaVenta);

            // 1. Traer lista de ventas del día
            List<Venta> ventasDelDia = ventaRepository.findByFechaVenta(fechaVenta);

            Double sumaTotal = 0.0;
            int cantidadVentas = 0;

            // 2. Bucle corregido (Declaramos 'Venta venta')
            for (Venta venta : ventasDelDia) {
                sumaTotal += venta.getTotal();
                cantidadVentas++;
            }

            // 3. Devolver DTO con los datos calculados
            return new VentasDiariasDTO(sumaTotal, cantidadVentas);
        }

        // Requerimiento 7: Mayor Venta
        @Override
        public MayorVentaDTO getMayorVenta() {
            List<Venta> listaVentas = this.getVentas();

            Venta ventaMayor = null;
            double maximoMonto = -1.0;

            // Buscamos la venta con el total más alto
            for (Venta v : listaVentas) {
                if (v.getTotal() > maximoMonto) {
                    maximoMonto = v.getTotal();
                    ventaMayor = v;
                }
            }

            // Mapeamos al DTO
            MayorVentaDTO dto = new MayorVentaDTO();
            if (ventaMayor != null) {
                dto.setCodigoVenta(ventaMayor.getCodigoVenta());
                dto.setTotal(ventaMayor.getTotal());
                dto.setCantidadProductos(ventaMayor.getListaProductos().size());
                dto.setNombreCliente(ventaMayor.getUnCliente().getNombre());
                dto.setApellidoCliente(ventaMayor.getUnCliente().getApellido());
            }
            return dto;
        }
    }



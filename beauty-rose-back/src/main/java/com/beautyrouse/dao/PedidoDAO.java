/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.beautyrouse.dao;

import com.beautyrouse.dto.ItemCarrito;
import com.beautyrouse.model.Cliente;
import com.beautyrouse.model.DetallePedido;
import com.beautyrouse.model.Pedido;
import com.beautyrouse.model.Producto;
import com.beautyrouse.util.HibernateUtil;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author Usuario
 */
public class PedidoDAO {

    public Pedido crearPedido(Long idCliente, List<ItemCarrito> items) throws Exception {
        Transaction tx = null;
        if (items == null || items.isEmpty()) {
            throw new Exception("El carrito está vacío");
        }
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            Cliente cliente = session.get(Cliente.class, idCliente);

            if (cliente == null) {
                throw new Exception("Cliente no encontrado");
            }

            Pedido pedido = new Pedido();
            pedido.setFecha(LocalDateTime.now());
            pedido.setEstado("PENDIENTE");
            pedido.setCliente(cliente);

            BigDecimal total = BigDecimal.ZERO;

            for (ItemCarrito item : items) {

                if (item.getCantidad() <= 0) {
                    throw new Exception("La cantidad debe ser mayor a cero");
                }

                Producto producto = session.get(Producto.class, item.getIdProducto());

                if (producto == null) {
                    throw new Exception("Producto no encontrado");
                }

                if (producto.getStock() < item.getCantidad()) {
                    throw new Exception("No hay stock suficiente de " + producto.getNombre());
                }

                producto.setStock(producto.getStock() - item.getCantidad());

                DetallePedido dp = new DetallePedido();
                dp.setProducto(producto);
                dp.setCantidad(item.getCantidad());
                dp.setPrecioUnitario(producto.getPrecio());

                pedido.agregarDetalle(dp);

                total = total.add(dp.getSubtotal());
            }

            pedido.setTotal(total);
            session.persist(pedido);
            tx.commit();
            return pedido;

        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }
    }

    public List<Pedido> listarPorCliente(Long idCliente) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "select distinct p from Pedido p left join fetch p.detalles "
                    + "where p.cliente.id = :idCliente order by p.fecha desc", Pedido.class)
                    .setParameter("idCliente", idCliente)
                    .list();
        }
    }

}

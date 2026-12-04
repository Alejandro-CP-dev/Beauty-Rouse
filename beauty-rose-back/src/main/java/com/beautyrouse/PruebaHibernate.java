/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.beautyrouse;

import com.beautyrouse.dao.CategoriaDAO;
import com.beautyrouse.dao.ClienteDAO;
import com.beautyrouse.dao.PedidoDAO;
import com.beautyrouse.dao.ProductoDAO;
import com.beautyrouse.dto.ItemCarrito;
import com.beautyrouse.model.Categoria;
import com.beautyrouse.model.Cliente;
import com.beautyrouse.model.DetallePedido;
import com.beautyrouse.model.Pedido;
import com.beautyrouse.model.Producto;
import com.beautyrouse.util.HibernateUtil;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author Jhon
 */
public class PruebaHibernate {

    public static void main(String[] args) {

        /* CategoriaDAO categoriaDAO = new CategoriaDAO();
        for (Categoria c : categoriaDAO.listar()) {
            System.out.println(c.getId() + " - " + c.getNombre());
        }
        ProductoDAO productoDAO = new ProductoDAO();
        for (Producto p : productoDAO.listar()) {
            System.out.println(p.getId() + " - " + p.getNombre());
        }
        for (Producto p : productoDAO.listarPorCategoria(2L)) {
            System.out.println(p.getId() + " - " + p.getNombre() + " - " + p.getCategoria().getNombre());
        }

        ClienteDAO clienteDAO = new ClienteDAO();

        Cliente encontrado = clienteDAO.buscarPorEmail("jhon@correo.com");
        System.out.println(encontrado == null ? "No existe" : encontrado.getNombre());

        Cliente noExiste = clienteDAO.buscarPorEmail("nadie@correo.com");
        System.out.println(noExiste == null ? "No existe" : noExiste.getNombre());
         
        List<ItemCarrito> items = new ArrayList<>();

        ItemCarrito i1 = new ItemCarrito();
        i1.setIdProducto(1L);
        i1.setCantidad(2);
        items.add(i1);

        try {
            Pedido p = new PedidoDAO().crearPedido(1L, items);
            System.out.println("Pedido creado #" + p.getId() + " por $" + p.getTotal());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
         */
        for (Pedido p : new PedidoDAO().listarPorCliente(1L)) {
            System.out.println("Pedido " + p.getId() + " total " + p.getTotal());
            for (DetallePedido d : p.getDetalles()) {
                System.out.println("   " + d.getProducto().getNombre() + " x" + d.getCantidad());
            }
        }
    }
}

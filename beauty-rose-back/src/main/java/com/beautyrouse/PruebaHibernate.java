/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.beautyrouse;

import com.beautyrouse.dao.CategoriaDAO;
import com.beautyrouse.dao.ProductoDAO;
import com.beautyrouse.model.Categoria;
import com.beautyrouse.model.Cliente;
import com.beautyrouse.model.DetallePedido;
import com.beautyrouse.model.Pedido;
import com.beautyrouse.model.Producto;
import com.beautyrouse.util.HibernateUtil;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author Jhon
 */
public class PruebaHibernate {

    public static void main(String[] args) {
        
        CategoriaDAO categoriaDAO = new CategoriaDAO();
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
        
    }
}

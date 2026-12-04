/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.beautyrouse.dao;

import com.beautyrouse.dto.ItemCarrito;
import com.beautyrouse.model.Cliente;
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
 * @author Jhon
 */
public class ProductoDAO {

    

    public List<Producto> listar() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Producto order by nombre", Producto.class).list();
        }
    }

    public List<Producto> listarPorCategoria(Long idCategoria) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Producto p where p.categoria.id = :idCat order by p.nombre", Producto.class).setParameter("idCat", idCategoria).list();
        }
    }
}

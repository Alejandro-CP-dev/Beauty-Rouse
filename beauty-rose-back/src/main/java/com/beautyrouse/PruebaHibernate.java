/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.beautyrouse;

import com.beautyrouse.model.Categoria;
import com.beautyrouse.model.Producto;
import com.beautyrouse.util.HibernateUtil;
import java.math.BigDecimal;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author Jhon
 */
public class PruebaHibernate {

    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

// get busca por clave primaria (1 = la categoría que guardaste antes)
        Categoria labiales = session.get(Categoria.class, 1L);

        Producto p = new Producto();
        p.setNombre("Labial Mate Rouge");
        p.setDescripcion("Labial de larga duración");
        p.setPrecio(new BigDecimal("32000"));
        p.setStock(40);
        p.setColor("#B0123F");
        p.setCategoria(labiales);   // aquí se crea la relación

        session.persist(p);
        tx.commit();
        session.close();

    }
}

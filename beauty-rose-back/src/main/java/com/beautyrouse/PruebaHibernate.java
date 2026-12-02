/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.beautyrouse;

import com.beautyrouse.model.Categoria;
import com.beautyrouse.util.HibernateUtil;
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
        
        Categoria c  = new Categoria();
        c.setNombre("Labiales");
        c.setDescripcion("Labiales mate y cremosos");
        
        session.persist(c);
        tx.commit();
        session.close();
        
        System.out.println("Guardada la categoia con id:" + c.getId());
        HibernateUtil.getSessionFactory().close();
                
    }
}

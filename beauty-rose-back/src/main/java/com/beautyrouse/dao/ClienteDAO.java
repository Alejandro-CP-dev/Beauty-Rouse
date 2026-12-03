package com.beautyrouse.dao;

import com.beautyrouse.model.Cliente;
import com.beautyrouse.util.HibernateUtil;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class ClienteDAO {

    public void guardar(Cliente cliente) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(cliente);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }
    }
    
    public Cliente buscarPorEmail(String email){        
        try (Session session = HibernateUtil.getSessionFactory().openSession()){
            return session.createQuery("from Cliente where email = :email", Cliente.class).setParameter("email", email).uniqueResult();
        } 
    } 
}

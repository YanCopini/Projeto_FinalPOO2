package com.mycompany.locadorayan.service;

import com.mycompany.locadorayan.model.Aluguel;
import com.mycompany.locadorayan.util.HibernateUtil;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class AluguelService {
    
    public void salvar(Aluguel aluguel) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(aluguel);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public List<Aluguel> listarTodos() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Aluguel", Aluguel.class).list();
        }
    }
}
package com.mycompany.locadorayan.service;

import com.mycompany.locadorayan.model.Veiculo;
import com.mycompany.locadorayan.util.HibernateUtil;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class VeiculoService {

    public void salvar(Veiculo veiculo) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(veiculo);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
            throw e;
        }
    }

    public List<Veiculo> listarTodos() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Veiculo", Veiculo.class).list();
        }
    }
    
    public void excluir(Veiculo veiculo) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            // Busca o veiculo real no banco
            Veiculo vReal = session.get(Veiculo.class, veiculo.getId());
            if (vReal != null) {
                session.remove(vReal);
            }
            transaction.commit();
        } catch (Exception e) {
             if (transaction != null) transaction.rollback();
             throw e;
        }
    }
}
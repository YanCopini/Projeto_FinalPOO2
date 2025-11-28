package com.mycompany.locadorayan.service;

import com.mycompany.locadorayan.model.Cliente;
import com.mycompany.locadorayan.util.HibernateUtil;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class ClienteService {

    public void salvar(Cliente cliente) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(cliente);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
            throw e; // Repassa o erro para a tela mostrar
        }
    }

    public List<Cliente> listarTodos() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Cliente", Cliente.class).list();
        }
    }
    
    public void excluir(Cliente cliente) {
         Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            // Busca o cliente real no banco antes de tentar apagar
            Cliente cReal = session.get(Cliente.class, cliente.getId());
            if (cReal != null) {
                session.remove(cReal);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw e; // Importante para avisar se tiver aluguel preso
        }
    }
}
package com.libro.service;

import com.libro.model.Libro;
import com.libro.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class LibroService {

    public void insertAll(List<Libro> libro) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            for (Libro p : libro) { session.persist(p); }
            tx.commit();
            System.out.println("✓ " + libro.size() + " libros inseridos!");
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("Erro: " + e.getMessage());
        }
    }

    public List<Libro> findLowStock(Integer min) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Libro WHERE stock < :min", Libro.class)
                    .setParameter("min", min).list();
        }
    }

    public List<Libro> priceIn(Double min, Double max) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                "FROM Libro WHERE autor >= :min AND autor <= :max", Libro.class)
                    .setParameter("min", min).setParameter("max", max).list();
        }
    }
}

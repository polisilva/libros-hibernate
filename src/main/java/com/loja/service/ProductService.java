package com.loja.service;

import com.loja.model.Produto;
import com.loja.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class ProductService {

    public void insertAll(List<Produto> produtos) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            for (Produto p : produtos) {
                session.persist(p);
            }

            tx.commit();
            System.out.println("✓ " + produtos.size() + " produtos inseridos com sucesso!");

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("Erro ao inserir produtos: " + e.getMessage());
        }
    }

    public List<Produto> findLowStock(Integer min) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                "FROM Produto WHERE stock < :min", Produto.class)
                .setParameter("min", min)
                .list();
        }
    }

    public List<Produto> priceIn(Double min, Double max) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                "FROM Produto WHERE preco >= :min AND preco <= :max", Produto.class)
                .setParameter("min", min)
                .setParameter("max", max)
                .list();
        }
    }
}
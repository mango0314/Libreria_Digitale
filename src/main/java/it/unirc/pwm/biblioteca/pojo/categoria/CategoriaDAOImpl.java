package it.unirc.pwm.biblioteca.pojo.categoria;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import it.unirc.pwm.biblioteca.util.HibernateUtil;

public class CategoriaDAOImpl implements CategoriaDAO {

    @Override
    public Categoria getCategoria(Categoria c) {
        return getCategoriaById(c.getId());
    }

    public Categoria getCategoriaById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        Categoria res = null;
        try {
            transaction = session.beginTransaction();

            res = session.createQuery(
                    "from Categoria ca where ca.id = :id", Categoria.class)
                .setParameter("id", id)
                .uniqueResult();

            transaction.commit();
        } catch (HibernateException e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
        return res;
    }

    @Override
    public List<Categoria> getCategorie() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        List<Categoria> res = new ArrayList<>();
        try {
            transaction = session.beginTransaction();

            res = session.createQuery(
                    "from Categoria ca order by ca.id", Categoria.class)
                .list();

            transaction.commit();
        } catch (HibernateException e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
        return res;
    }

     

    @Override
    public boolean salvaCategoria(Categoria c) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        boolean esito = false;
        try {
            transaction = session.beginTransaction();

            session.persist(c); // l'id generato viene scritto nell'oggetto

            transaction.commit();
            esito = true;
        } catch (HibernateException e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
        return esito;
    }

      
}
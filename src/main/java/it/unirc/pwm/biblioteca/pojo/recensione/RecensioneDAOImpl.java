package it.unirc.pwm.biblioteca.pojo.recensione;

import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import it.unirc.pwm.biblioteca.pojo.libro.Libro;
import it.unirc.pwm.biblioteca.pojo.utente.Utente;
import it.unirc.pwm.biblioteca.pojo.utente.UtenteDAOImpl;
import it.unirc.pwm.biblioteca.util.HibernateUtil;

public class RecensioneDAOImpl implements RecensioneDAO {
	 private static final Logger LOGGER =
	            LogManager.getLogger(RecensioneDAOImpl.class);
	    

    protected RecensioneDAOImpl() {}

    public Recensione getRecensione(Recensione recensione) {
        return getRecensioneById(recensione.getId());
    }

    public Recensione getRecensioneById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        Recensione res = null;
        try {
            transaction = session.beginTransaction();

            res = session.createQuery(
                    "from Recensione r where r.id = :id", Recensione.class)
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

    public List<Recensione> getRecensioni() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        List<Recensione> res = new ArrayList<>();
        try {
            transaction = session.beginTransaction();

            res = session.createQuery(
                    "from Recensione r order by r.id", Recensione.class)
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
    
    
    public List<Recensione> getRecensioniByUtente(Utente u) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        List<Recensione> res = new ArrayList<>();

        try {
            transaction = session.beginTransaction();

            res = session.createQuery(
                    "SELECT r FROM Recensione r "
                  + "JOIN FETCH r.libro "
                  + "WHERE r.utente = :utente "
                  + "ORDER BY r.dataRecensione DESC",
                    Recensione.class)
                .setParameter("utente", u)
                .list();

            transaction.commit();

        } catch (HibernateException e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();

        } finally {
            session.close();
        }

        return res;
    }
    public List<Recensione> getRecensioniByLibro(Libro l) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        List<Recensione> res = new ArrayList<>();
        try {
            transaction = session.beginTransaction();

            res = session.createQuery(
                    "from Recensione r where r.libro = :libro order by r.id", Recensione.class)
            		.setParameter("libro", l)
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

       

    public boolean salvaRecensione(Recensione r) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        boolean esito = false;
        try {
            transaction = session.beginTransaction();

            session.persist(r); // l'id generato viene scritto nell'oggetto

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

    public boolean modificaRecensione(Recensione r) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        boolean esito = false;
        try {
            transaction = session.beginTransaction();

            session.merge(r);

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

    public boolean eliminaRecensione(Recensione r) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        boolean esito = false;
        try {
            transaction = session.beginTransaction();

            int righe = session.createMutationQuery(
                    "delete from Recensione r where r.id = :id")
                .setParameter("id", r.getId())
                .executeUpdate();

            transaction.commit();
            esito = (righe == 1);
        } catch (HibernateException e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
        return esito;
    }
}
package it.unirc.pwm.biblioteca.pojo.lingua;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import it.unirc.pwm.biblioteca.util.HibernateUtil;

public class LinguaDAOImpl implements LinguaDAO {

    @Override
    public Lingua getLingua(Lingua c) {
        return getLinguaById(c.getId());
    }

    public Lingua getLinguaById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        Lingua res = null;
        try {
            transaction = session.beginTransaction();

            res = session.createQuery(
                    "from Lingua l where l.id = :id", Lingua.class)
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
    public List<Lingua> getLingue() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        List<Lingua> res = new ArrayList<>();
        try {
            transaction = session.beginTransaction();

            res = session.createQuery(
                    "from Lingua l order by l.code", Lingua.class)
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

      
}
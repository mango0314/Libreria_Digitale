package it.unirc.pwm.biblioteca.pojo.editore;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import it.unirc.pwm.biblioteca.util.HibernateUtil;

public class EditoreDAOImpl implements EditoreDAO {

    @Override
    public Editore getEditore(Editore e) {
        return getEditoreById(e.getId());
    }

    public Editore getEditoreById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        Editore res = null;
        try {
            transaction = session.beginTransaction();

            res = session.createQuery(
                    "from Editore e where e.id = :id", Editore.class)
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
    public List<Editore> getEditori() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        List<Editore> res = new ArrayList<>();
        try {
            transaction = session.beginTransaction();

            res = session.createQuery(
                    "from Editore e order by e.id", Editore.class)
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
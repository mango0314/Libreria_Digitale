package it.unirc.pwm.biblioteca.pojo.autore;

import java.util.ArrayList;
import java.util.List;


import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import it.unirc.pwm.biblioteca.util.HibernateUtil;

public class AutoreDAOImpl implements AutoreDAO {

	protected AutoreDAOImpl() {}

	public Autore getAutoreById(int id) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction transaction = null;
		Autore res = null;
		try {
			transaction = session.beginTransaction();

			res = session.createQuery(
					"from Autore a where a.id = :id", Autore.class)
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

	public Autore getAutore(Autore autore) {
		return getAutoreById(autore.getId());
	}
	
	public Autore getAutoreByNomeCognome(String nome, String cognome) {

	    Session session = HibernateUtil.getSessionFactory().openSession();
	    Transaction transaction = null;
	    Autore autore = null;

	    try {
	        transaction = session.beginTransaction();

	        autore = session.createQuery(
	                "from Autore a "
	              + "where lower(a.nome) = :nome "
	              + "and lower(a.cognome) = :cognome",
	                Autore.class
	        )
	        .setParameter("nome", nome.toLowerCase())
	        .setParameter("cognome", cognome.toLowerCase())
	        .uniqueResult();

	        transaction.commit();

	    } catch (HibernateException e) {
	        if (transaction != null) {
	            transaction.rollback();
	        }
	        e.printStackTrace();
	    } finally {
	        session.close();
	    }

	    return autore;
	}

	public List<Autore> getAutori() {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction transaction = null;
		List<Autore> res = new ArrayList<>();
		try {
			transaction = session.beginTransaction();

			res = session.createQuery(
					"from Autore a order by a.id", Autore.class)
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

	// Ricerca per nome e cognome (supporta anche "nome cognome")
	public List<Autore> cercaAutore(String termine) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction transaction = null;
		List<Autore> res = new ArrayList<>();
		try {
			transaction = session.beginTransaction();

			String[] parti = termine.trim().split("\\s+");
			if (parti.length == 2) {
				String p1 = "%" + parti[0].toLowerCase() + "%";
				String p2 = "%" + parti[1].toLowerCase() + "%";
				res = session.createQuery(
						"from Autore a where (lower(a.nome) like :p1 and lower(a.cognome) like :p2) "
								+ "or (lower(a.nome) like :p2 and lower(a.cognome) like :p1) "
								+ "order by a.nome, a.cognome", Autore.class)
						.setParameter("p1", p1)
						.setParameter("p2", p2)
						.list();
			} else {
				String r = "%" + termine.trim().toLowerCase() + "%";
				res = session.createQuery(
						"from Autore a where lower(a.nome) like :r or lower(a.cognome) like :r "
								+ "order by a.nome, a.cognome", Autore.class)
						.setParameter("r", r)
						.list();
			}

			transaction.commit();
		} catch (HibernateException e) {
			if (transaction != null) transaction.rollback();
			e.printStackTrace();
		} finally {
			session.close();
		}
		return res;
	}


	
	public boolean salvaAutore(Autore autore) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction transaction = null;
		boolean esito = false;
		try {
			transaction = session.beginTransaction();

			session.persist(autore); // l'id generato viene scritto nell'oggetto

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

	public boolean modificaAutore(Autore a) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction transaction = null;
		boolean esito = false;
		try {
			transaction = session.beginTransaction();

			session.merge(a);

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

	public boolean eliminaAutore(Autore autore) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction transaction = null;
		boolean esito = false;
		try {
			transaction = session.beginTransaction();

			// Controllo libri associati: adatta "libri" al nome reale della collezione
			Long n = session.createQuery(
					"select count(l) from Libro l join l.autori au where au.id = :id", Long.class)
					.setParameter("id", autore.getId())
					.uniqueResult();

			if (n != null && n > 0) {
				transaction.rollback();
				System.err.println("Impossibile eliminare un autore associato a un libro");
				return false;
			}

			int righe = session.createMutationQuery(
					"delete from Autore a where a.idAutore = :id")
					.setParameter("id", autore.getId())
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
package it.unirc.pwm.biblioteca.pojo.prestito;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import it.unirc.pwm.biblioteca.pojo.libro.Libro;
import it.unirc.pwm.biblioteca.pojo.utente.Utente;
import it.unirc.pwm.biblioteca.util.HibernateUtil;

public class PrestitoDAOImpl implements PrestitoDAO {

	protected PrestitoDAOImpl() {}

	public Prestito getPrestito(Prestito p) {
		return getPrestitoById(p.getId());
	}

	public Prestito getPrestitoById(int id) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction transaction = null;
		Prestito res = null;
		try {
			transaction = session.beginTransaction();

			res = session.createQuery(
					"from Prestito p where p.id = :id", Prestito.class)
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

	public List<Prestito> getPrestiti() {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction transaction = null;
		List<Prestito> res = new ArrayList<>();
		try {
			transaction = session.beginTransaction();

			res = session.createQuery(
	                "SELECT DISTINCT p "
	              + "FROM Prestito p "
	              + "LEFT JOIN FETCH p.libro "
	              + "LEFT JOIN FETCH p.utente "
	              + "ORDER BY p.id",
	                Prestito.class
	        )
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


	public List<Prestito> getPrestitiByUtente(Utente u) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction transaction = null;
		List<Prestito> res = new ArrayList<>();
		try {
			transaction = session.beginTransaction();

			res = session.createQuery(
					"SELECT p "
							+ "FROM Prestito p "
							+ "LEFT JOIN FETCH p.libro "
							+ "LEFT JOIN FETCH p.utente "
							+ "WHERE p.utente = :utente "
							+ "ORDER BY p.dataInizio desc",
							Prestito.class
					)
					.setParameter("utente", u)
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
	

	public List<Prestito> getPrestitiByMemberId(String memberId) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction transaction = null;
		List<Prestito> res = new ArrayList<>();
		try {
			transaction = session.beginTransaction();

			res = session.createQuery(
					"SELECT p "
							+ "FROM Prestito p "
							+ "LEFT JOIN FETCH p.libro "
							+ "LEFT JOIN FETCH p.utente "
							+ "WHERE p.utente.memberId = :memberId "
							+ "ORDER BY p.dataInizio desc",
							Prestito.class
					)
					.setParameter("memberId", memberId)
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

	public List<Prestito> getPrestitiByLibro(Libro l) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction transaction = null;
		List<Prestito> res = new ArrayList<>();
		try {
			transaction = session.beginTransaction();

			res = session.createQuery(
					"from Prestito p where p.libro = :libro order by p.id", Prestito.class)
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




	public boolean salvaPrestito(Prestito p) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction transaction = null;
		boolean esito = false;
		try {
			transaction = session.beginTransaction();

			session.persist(p); // l'id generato viene scritto nell'oggetto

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
	
	public boolean richiediPrestito(Libro libro, Utente utente) {
	    Session session = HibernateUtil.getSessionFactory().openSession();
	    Transaction transaction = null;
	    boolean esito = false;
	    try {
	        transaction = session.beginTransaction();

	        // 1. segna il libro come non disponibile
	        libro.setDisponibilita(false);
	        session.merge(libro);

	        // 2. crea il prestito in elaborazione
	        Prestito p = new Prestito();
	        p.setUtente(utente);
	        p.setLibro(libro);
	        p.setStato(0); // IN_ELABORAZIONE
	        session.persist(p);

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
	
	public boolean accettaPrestito(Prestito p) {
	    Session session = HibernateUtil.getSessionFactory().openSession();
	    Transaction transaction = null;
	    boolean esito = false;
	    try {
	        transaction = session.beginTransaction();

	        
	        LocalDate oggi = LocalDate.now();
	        LocalDate traUnMese = oggi.plusMonths(1);

	        java.sql.Date dataInizio = java.sql.Date.valueOf(oggi);
	        java.sql.Date dataFine = java.sql.Date.valueOf(traUnMese);

	        p.setStato(1);
	        p.setDataInizio(dataInizio);
	        p.setDataFine(dataFine);
	        session.merge(p);

	        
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
	
	public boolean Restituito(Prestito p, Libro l) {
	    Session session = HibernateUtil.getSessionFactory().openSession();
	    Transaction transaction = null;
	    boolean esito = false;
	    try {
	        transaction = session.beginTransaction();

	        l.setDisponibilita(true);
	        

	        LocalDate oggi = LocalDate.now();
	        java.sql.Date dataRestituzione = java.sql.Date.valueOf(oggi);

	        p.setStato(2);
	        p.setDataRestituzione(dataRestituzione);
	        
	        session.merge(l);

	        session.merge(p);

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

	public boolean modificaPrestito(Prestito p) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction transaction = null;
		boolean esito = false;
		try {
			transaction = session.beginTransaction();

			session.merge(p);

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

	public boolean eliminaPrestito(Prestito p) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction transaction = null;
		boolean esito = false;
		try {
			transaction = session.beginTransaction();

			int righe = session.createMutationQuery(
					"delete from Prestito p where p.id = :id")
					.setParameter("id", p.getId())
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
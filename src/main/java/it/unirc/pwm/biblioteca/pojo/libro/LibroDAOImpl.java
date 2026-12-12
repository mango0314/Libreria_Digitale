package it.unirc.pwm.biblioteca.pojo.libro;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import it.unirc.pwm.biblioteca.pojo.autore.Autore;
import it.unirc.pwm.biblioteca.pojo.categoria.Categoria;
import it.unirc.pwm.biblioteca.util.HibernateUtil;

public class LibroDAOImpl implements LibroDAO {

	protected LibroDAOImpl() {}

	public Libro getLibro(Libro libro) {
		return getLibroById(libro.getId());
	}

	public Libro getLibroById(int id) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction transaction = null;
		Libro res = null;
		try {
			transaction = session.beginTransaction();

			res = session.createQuery(
					"from Libro l where l.id = :id", Libro.class)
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
	
	
	
	public Libro getLibroByIsbn(String isbn) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction transaction = null;
		Libro res = null;
		try {
			transaction = session.beginTransaction();

			res = session.createQuery(
					"from Libro l where l.isbn = :isbn", Libro.class)
					.setParameter("isbn", isbn)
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
	public List<Libro> getLibri() {

		System.out.println("[CATALOGO] 1 - Prima della SessionFactory");

		var factory = HibernateUtil.getSessionFactory();

		System.out.println("[CATALOGO] 2 - SessionFactory disponibile");

		try (Session session = factory.openSession()) {

			System.out.println("[CATALOGO] 3 - Sessione aperta");

			Transaction transaction = null;

			try {
				transaction = session.beginTransaction();

				System.out.println("[CATALOGO] 4 - Prima della query");

				List<Libro> libri = session.createQuery(
						"from Libro l order by l.id",
						Libro.class
						).getResultList();

				System.out.println(
						"[CATALOGO] 5 - Query terminata: "
								+ libri.size() + " libri"
						);

				transaction.commit();

				System.out.println("[CATALOGO] 6 - Commit completato");

				return libri;

			} catch (RuntimeException e) {
				if (transaction != null && transaction.isActive()) {
					transaction.rollback();
				}

				e.printStackTrace();
				throw e;
			}
		}
	}


	// Ricerca per titolo
	public List<Libro> cercaLibroByTitolo(String titolo) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction transaction = null;
		List<Libro> res = new ArrayList<>();
		try {
			transaction = session.beginTransaction();

			String r = "%" + titolo.trim().toLowerCase() + "%";
			res = session.createQuery(
					"from Libro l where lower(l.titolo) like :t order by l.titolo", Libro.class)
					.setParameter("t", r)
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


	public boolean hasPrestitoInCorso(Integer idLibro) {

		Session session = HibernateUtil.getSessionFactory().openSession();

		try {
			Long numeroPrestiti = session.createQuery(
					"select count(p) from Prestito p "
							+ "where p.libro.id = :idLibro "
							+ "and p.dataRestituzione is null "
							+ "and (p.stato = 0 or p.stato = 1)",
							Long.class
					)
					.setParameter("idLibro", idLibro)
					.uniqueResult();

			return numeroPrestiti != null && numeroPrestiti > 0;

		} finally {
			session.close();
		}
	}

	public List<Libro> cercaLibriByCategoria(Categoria categoria) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction transaction = null;
		List<Libro> res = new ArrayList<>();
		try {
			transaction = session.beginTransaction();

			res = session.createQuery(
					"from Libro l where l.categoria.id = :id order by l.titolo", Libro.class)
					.setParameter("id", categoria.getId())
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
	public List<Libro> cerca(String titolo, String autore, Integer idCategoria, Integer idLingua) {

		boolean hasTitolo    = titolo != null && !titolo.isBlank();
		boolean hasAutore    = autore != null && !autore.isBlank();
		boolean hasCategoria = idCategoria != null;
		boolean hasLingua    = idLingua != null;

		StringBuilder hql = new StringBuilder("select distinct l from Libro l ");
		Map<String, Object> params = new HashMap<>();

		if (hasAutore) {
			hql.append("left join l.autores a ");   // nome della collection nel POJO Libro
		}
		hql.append("where 1=1");

		if (hasTitolo) {
			hql.append(" and lower(l.titolo) like :titolo");
			params.put("titolo", "%" + titolo.trim().toLowerCase() + "%");
		}
		if (hasAutore) {
			hql.append(" and (lower(a.nome) like :autore"
					+ " or lower(a.cognome) like :autore"
					+ " or lower(concat(a.nome, ' ', a.cognome)) like :autore)");
			params.put("autore", "%" + autore.trim().toLowerCase() + "%");
		}
		if (hasCategoria) {
			hql.append(" and l.categoria.id = :idCategoria");
			params.put("idCategoria", idCategoria);
		}
		if (hasLingua) {
			hql.append(" and l.lingua.id = :idLingua");
			params.put("idLingua", idLingua);
		}

		hql.append(" order by l.titolo");

		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			Transaction transaction = null;
			try {
				transaction = session.beginTransaction();

				var query = session.createQuery(hql.toString(), Libro.class);
				params.forEach(query::setParameter);
				List<Libro> res = query.getResultList();

				transaction.commit();
				return res;

			} catch (RuntimeException e) {
				if (transaction != null && transaction.isActive()) {
					transaction.rollback();
				}
				e.printStackTrace();
				throw e;
			}
		}
	} 

	
	@Override
	public List<Libro> cercaJSON(String titolo, String autore, Integer idCategoria, Integer idLingua) {

	    boolean hasTitolo    = titolo != null && !titolo.isBlank();
	    boolean hasAutore    = autore != null && !autore.isBlank();
	    boolean hasCategoria = idCategoria != null;
	    boolean hasLingua    = idLingua != null;

	    // fetch join SEMPRE: carica gli autori insieme al libro
	    StringBuilder hql = new StringBuilder(
	            "select distinct l from Libro l left join fetch l.autores a ");
	    Map<String, Object> params = new HashMap<>();

	    hql.append("where 1=1");

	    if (hasTitolo) {
	        hql.append(" and lower(l.titolo) like :titolo");
	        params.put("titolo", "%" + titolo.trim().toLowerCase() + "%");
	    }
	    if (hasAutore) {
	        hql.append(" and (lower(a.nome) like :autore"
	                + " or lower(a.cognome) like :autore"
	                + " or lower(concat(a.nome, ' ', a.cognome)) like :autore)");
	        params.put("autore", "%" + autore.trim().toLowerCase() + "%");
	    }
	    if (hasCategoria) {
	        hql.append(" and l.categoria.id = :idCategoria");
	        params.put("idCategoria", idCategoria);
	    }
	    if (hasLingua) {
	        hql.append(" and l.lingua.id = :idLingua");
	        params.put("idLingua", idLingua);
	    }

	    hql.append(" order by l.titolo");

	    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
	        Transaction transaction = null;
	        try {
	            transaction = session.beginTransaction();

	            var query = session.createQuery(hql.toString(), Libro.class);
	            params.forEach(query::setParameter);
	            List<Libro> res = query.getResultList();

	            transaction.commit();
	            return res;

	        } catch (RuntimeException e) {
	            if (transaction != null && transaction.isActive()) {
	                transaction.rollback();
	            }
	            e.printStackTrace();
	            throw e;
	        }
	    }
	}

	// Ricerca unificata con filtro categoria opzionale
	public List<Libro> getBySearchWithFilter(String searchTerm, String nomeCategoria) {
		if ((searchTerm == null || searchTerm.trim().isEmpty())
				&& (nomeCategoria == null || nomeCategoria.trim().isEmpty())) {
			return getLibri();
		}

		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction transaction = null;
		List<Libro> res = new ArrayList<>();
		try {
			transaction = session.beginTransaction();

			StringBuilder hql = new StringBuilder(
					"select distinct l from Libro l "
							+ "left join l.autori a where 1=1");

			if (searchTerm != null && !searchTerm.trim().isEmpty()) {
				hql.append(" and (lower(l.titolo) like :s or lower(l.descrizione) like :s "
						+ "or lower(a.nome) like :s or lower(a.cognome) like :s)");
			}
			if (nomeCategoria != null && !nomeCategoria.trim().isEmpty()) {
				hql.append(" and lower(l.categoria.nome) = :cat");
			}
			hql.append(" order by l.titolo");

			var query = session.createQuery(hql.toString(), Libro.class);

			if (searchTerm != null && !searchTerm.trim().isEmpty()) {
				query.setParameter("s", "%" + searchTerm.trim().toLowerCase() + "%");
			}
			if (nomeCategoria != null && !nomeCategoria.trim().isEmpty()) {
				query.setParameter("cat", nomeCategoria.trim().toLowerCase());
			}

			res = query.list();

			transaction.commit();
		} catch (HibernateException e) {
			if (transaction != null) transaction.rollback();
			e.printStackTrace();
		} finally {
			session.close();
		}
		return res;
	}

	public boolean salvaLibro(Libro libro) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction transaction = null;
		boolean esito = false;
		try {
			transaction = session.beginTransaction();

			session.persist(libro); // l'id generato viene scritto nell'oggetto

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

	public boolean modificaLibro(Libro libro) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction transaction = null;
		boolean esito = false;
		try {
			transaction = session.beginTransaction();

			session.merge(libro);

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
	
	
	
	public boolean salvaLibroConAutori(Libro libro, Integer[] idAutori, Autore nuovoAutore) {

	    Session session = HibernateUtil.getSessionFactory().openSession();
	    Transaction transaction = null;
	    boolean esito = false;

	    try {
	        transaction = session.beginTransaction();

	        // Autori già esistenti selezionati nel modal
	        if (idAutori != null) {
	            for (Integer idAutore : idAutori) {

	                Autore autore = session.createQuery(
	                        "from Autore a where a.id = :idAutore",
	                        Autore.class
	                )
	                .setParameter("idAutore", idAutore)
	                .uniqueResult();

	                if (autore != null) {
	                    libro.getAutores().add(autore);
	                }
	            }
	        }

	        // Nuovo autore, se inserito
	        if (nuovoAutore != null) {

	            Autore autoreEsistente = session.createQuery(
	                    "from Autore a "
	                  + "where lower(a.nome) = :nome "
	                  + "and lower(a.cognome) = :cognome",
	                    Autore.class
	            )
	            .setParameter("nome", nuovoAutore.getNome().toLowerCase())
	            .setParameter("cognome", nuovoAutore.getCognome().toLowerCase())
	            .uniqueResult();

	            if (autoreEsistente != null) {
	                nuovoAutore = autoreEsistente;
	            } else {
	                session.persist(nuovoAutore);
	            }

	            libro.getAutores().add(nuovoAutore);
	        }

	        // Salvataggio libro e relazioni
	        session.persist(libro);

	        transaction.commit();
	        esito = true;

	    } catch (HibernateException e) {
	        if (transaction != null) {
	            transaction.rollback();
	        }
	        e.printStackTrace();
	    } finally {
	        session.close();
	    }

	    return esito;
	}

	public boolean eliminaLibro(Libro libro) {

		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction transaction = null;
		boolean esito = false;

		try {
			transaction = session.beginTransaction();

			Libro libroGestito = session.merge(libro);

			libroGestito.getAutores().clear();

			session.remove(libroGestito);

			transaction.commit();
			esito = true;

		} catch (HibernateException e) {
			if (transaction != null) {
				transaction.rollback();
			}
			e.printStackTrace();
		} finally {
			session.close();
		}

		return esito;
	}
}
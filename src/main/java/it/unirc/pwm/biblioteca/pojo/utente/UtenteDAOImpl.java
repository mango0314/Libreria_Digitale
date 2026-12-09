package it.unirc.pwm.biblioteca.pojo.utente;

import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.exception.ConstraintViolationException;

import it.unirc.pwm.biblioteca.util.HibernateUtil;
import it.unirc.pwm.biblioteca.util.MemberIdGenerator;

public class UtenteDAOImpl implements UtenteDAO {

    protected UtenteDAOImpl() {}
    
    private static final Logger DAO_LOGGER =
            LogManager.getLogger(UtenteDAOImpl.class);
    
    

   
    
 
    @Override
    public String registra(Utente u) {

        DAO_LOGGER.info("=== INIZIO registra() ===");
        DAO_LOGGER.info("Email: {}", u.getEmail());
        DAO_LOGGER.info("Nome: {}", u.getNome());
        DAO_LOGGER.info("Cognome: {}", u.getCognome());
        DAO_LOGGER.info("Data nascita: {}", u.getDataNascita());
        DAO_LOGGER.info("Telefono: {}", u.getTelefono());
        DAO_LOGGER.info("Password presente: {}",
                u.getPassword() != null && !u.getPassword().isEmpty());

        u.setSegretario(false);

        for (int i = 1; i <= 5; i++) {

            String memberIdGenerato = MemberIdGenerator.generate();
            u.setMemberId(memberIdGenerato);

            DAO_LOGGER.info("Tentativo {} di salvataggio", i);
            DAO_LOGGER.info("Member id generato: {}", memberIdGenerato);

            Transaction tx = null;

            try (Session s = HibernateUtil.getSessionFactory().openSession()) {

                tx = s.beginTransaction();

                DAO_LOGGER.info("Persist dell'utente in corso...");

                s.persist(u);

                DAO_LOGGER.info("Commit della transazione in corso...");

                tx.commit();

                DAO_LOGGER.info("Commit completato.");
                DAO_LOGGER.info("=== FINE registra(): SUCCESS ===");

                return u.getMemberId();

            } catch (ConstraintViolationException e) {

                DAO_LOGGER.error("ConstraintViolationException durante il salvataggio", e);
                DAO_LOGGER.error("Messaggio violazione: {}", e.getMessage());

                if (tx != null && tx.isActive()) {
                    tx.rollback();
                    DAO_LOGGER.warn("Transazione eseguita in rollback.");
                }

                String messaggio = String.valueOf(e.getMessage());

                if (!messaggio.contains("uq_utente_member_id")) {
                    DAO_LOGGER.error("Violazione non legata al member_id. Interrompo il salvataggio.");
                    throw e;
                }

                DAO_LOGGER.warn("Collisione sul member_id. Riprovo con un nuovo id.");

            } catch (Exception e) {
                DAO_LOGGER.error("Eccezione imprevista durante il salvataggio", e);

                if (tx != null && tx.isActive()) {
                    tx.rollback();
                    DAO_LOGGER.warn("Transazione eseguita in rollback.");
                }

                throw e;
            }
        }

        DAO_LOGGER.error("Impossibile generare un member_id dopo 5 tentativi.");
        throw new IllegalStateException("Impossibile generare member_id");
    }
    
    public Utente loginHQL(String email, String password) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        Utente res = null;
        try {
            transaction = session.beginTransaction();

            res = session.createQuery(
                    "from Utente u where u.email = :email and u.password = :pass", Utente.class)
                .setParameter("email", email)
                .setParameter("pass", password)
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
    
    
    
    public Utente getUtente(Utente u) {
        return getUtenteById(u.getId());
    }
    
    
    
    public List<Utente> getUtenti() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        List<Utente> res = new ArrayList<>();
        try {
            transaction = session.beginTransaction();

            res = session.createQuery(
                    "from Utente u order by u.id", Utente.class)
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
    
    
    
    public Utente getUtenteById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        Utente res = null;
        try {
            transaction = session.beginTransaction();

            res = session.createQuery(
                    "from Utente u where u.id = :id", Utente.class)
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
    
    public Utente getUtenteByMember_Id(String memberId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        Utente res = null;
        try {
            transaction = session.beginTransaction();

            res = session.createQuery(
                    "from Utente u where u.memberId = :memberId", Utente.class)
                .setParameter("memberId", memberId)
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
    public boolean getUtenteByEmail(String email) {

        if (email == null || email.trim().isEmpty()) {
            return false;
        }

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            Utente trovato = session.createQuery(
                    "from Utente u where lower(u.email) = :email", Utente.class)
                .setParameter("email", email.trim().toLowerCase())
                .uniqueResult();

            return trovato != null;

        } catch (HibernateException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    
    
 // Ricerca per nome e cognome (supporta anche "nome cognome" in ordine invertito)
    public List<Utente> cercaUtente(String termine) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        List<Utente> res = new ArrayList<>();
        try {
            transaction = session.beginTransaction();

            String[] parti = termine.trim().split("\\s+");
            if (parti.length == 2) {
                String p1 = "%" + parti[0].toLowerCase() + "%";
                String p2 = "%" + parti[1].toLowerCase() + "%";
                res = session.createQuery(
                        "from Utente u where (lower(u.nome) like :p1 and lower(u.cognome) like :p2) "
                      + "or (lower(u.nome) like :p2 and lower(u.cognome) like :p1) "
                      + "order by u.nome, u.cognome", Utente.class)
                    .setParameter("p1", p1)
                    .setParameter("p2", p2)
                    .list();
            } else {
                String r = "%" + termine.trim().toLowerCase() + "%";
                res = session.createQuery(
                        "from Utente u where lower(u.nome) like :r or lower(u.cognome) like :r "
                      + "order by u.nome, u.cognome", Utente.class)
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
    
    
    
    public boolean modificaUtente(Utente u) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        boolean esito = false;
        try {
            transaction = session.beginTransaction();

            session.merge(u);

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
    
    
    
    public boolean salvaUtente(Utente u) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        boolean esito = false;
        try {
            transaction = session.beginTransaction();

            session.persist(u); // l'id generato viene scritto nell'oggetto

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

    

    public boolean eliminaUtente(Utente u) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        boolean esito = false;
        try {
            transaction = session.beginTransaction();
            

            //   DA CONTROLLARE!!! Controllo prestiti associati
            Long nPrestiti = session.createQuery(
                    "select count(p) from Prestito p where p.utente.id = :id and p.stato in (0,1)", Long.class)
                .setParameter("id", u.getId())
                .uniqueResult();

            if ((nPrestiti != null && nPrestiti > 0)) {
                transaction.rollback();
                System.err.println("Impossibile eliminare un utente con prestiti associati");
                return false;
            }

            int righe = session.createMutationQuery(
                    "delete from Utente u where u.id = :id")
                .setParameter("id", u.getId())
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
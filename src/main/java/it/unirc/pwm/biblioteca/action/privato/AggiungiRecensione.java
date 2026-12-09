package it.unirc.pwm.biblioteca.action.privato;

import java.sql.Date;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.biblioteca.pojo.libro.Libro;
import it.unirc.pwm.biblioteca.pojo.libro.LibroDAO;
import it.unirc.pwm.biblioteca.pojo.libro.LibroDAOFactory;
import it.unirc.pwm.biblioteca.pojo.recensione.Recensione;
import it.unirc.pwm.biblioteca.pojo.recensione.RecensioneDAO;
import it.unirc.pwm.biblioteca.pojo.recensione.RecensioneDAOFactory;
import it.unirc.pwm.biblioteca.pojo.utente.Utente;
import it.unirc.pwm.biblioteca.util.UserAware;

public class AggiungiRecensione extends ActionSupport implements UserAware {

    private static final long serialVersionUID = 1L;
    private static final Logger LOGGER =
            LogManager.getLogger(AggiungiRecensione.class);

    private Utente utente;

    private Integer idLibro;
    private Integer stelle;
    private String testo;

    @Override
    public String execute() {
        try {
            if (idLibro == null) {
                addActionError("Libro non valido.");
                return ERROR;
            }

            if (stelle == null || stelle < 1 || stelle > 5) {
                addFieldError("stelle", "Seleziona un voto da 1 a 5 stelle.");
                return INPUT;
            }

            

            LibroDAO libroDAO = LibroDAOFactory.getDAO();
            Libro libro = libroDAO.getLibroById(idLibro);

            if (libro == null) {
                addActionError("Libro non trovato.");
                return ERROR;
            }

            Recensione recensione = new Recensione();
            recensione.setUtente(utente);
            recensione.setLibro(libro);
            recensione.setStelle(stelle);
            
            if (testo != null && !testo.trim().isEmpty()) {
                recensione.setTesto(testo.trim());
            } else {
                recensione.setTesto(null);
            }
            recensione.setDataRecensione(new Date(System.currentTimeMillis()));

            RecensioneDAO recensioneDAO = RecensioneDAOFactory.getDAO();
            recensioneDAO.salvaRecensione(recensione);

            addActionMessage("Recensione pubblicata correttamente.");
            return SUCCESS;

        } catch (Exception e) {
            LOGGER.error("Errore durante il salvataggio della recensione", e);
            addActionError("Impossibile pubblicare la recensione. Riprova più tardi.");
            return ERROR;
        }
    }

    public Integer getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(Integer idLibro) {
        this.idLibro = idLibro;
    }

    public Integer getStelle() {
        return stelle;
    }

    public void setStelle(Integer stelle) {
        this.stelle = stelle;
    }

    public String getTesto() {
        return testo;
    }

    public void setTesto(String testo) {
        this.testo = testo;
    }

    @Override
    public void setUtente(Utente utente) {
        this.utente = utente;
    }
}
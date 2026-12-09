package it.unirc.pwm.biblioteca.action.privato.segretario;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.biblioteca.pojo.libro.Libro;
import it.unirc.pwm.biblioteca.pojo.libro.LibroDAOFactory;
import it.unirc.pwm.biblioteca.pojo.utente.Utente;
import it.unirc.pwm.biblioteca.util.UserAware;

public class EliminaLibro extends ActionSupport implements UserAware {

    private static final long serialVersionUID = 1L;
    private static final Logger LOGGER = LogManager.getLogger(EliminaLibro.class);

    private Utente utente;

    private Integer idLibro;

    @Override
    public void setUtente(Utente utente) {
        this.utente = utente;
    }

    @Override
    public String execute() {

        if (utente == null || !utente.isSegretario()) {
            addActionError("Non hai i permessi per eliminare un libro.");
            return ERROR;
        }

        if (idLibro == null) {
            addActionError("Libro non selezionato.");
            return ERROR;
        }

        Libro libro = LibroDAOFactory.getDAO().getLibroById(idLibro);

        if (libro == null) {
            addActionError("Il libro selezionato non esiste.");
            return ERROR;
        }

        // Controllo di sicurezza e integrità dei dati
        if (LibroDAOFactory.getDAO().hasPrestitoInCorso(idLibro)) {
            addActionError("Non è possibile eliminare un libro con un prestito attivo o in elaborazione.");
            return ERROR;
        }

        boolean eliminato = LibroDAOFactory.getDAO().eliminaLibro(libro);

        if (!eliminato) {
            addActionError("Errore durante l'eliminazione del libro.");
            return ERROR;
        }

        LOGGER.info("Libro eliminato correttamente. idLibro={}", idLibro);

        addActionMessage("Libro eliminato correttamente.");
        return SUCCESS;
    }

    public Integer getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(Integer idLibro) {
        this.idLibro = idLibro;
    }
}
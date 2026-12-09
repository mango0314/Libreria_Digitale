package it.unirc.pwm.biblioteca.action.privato.segretario;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.biblioteca.pojo.recensione.Recensione;
import it.unirc.pwm.biblioteca.pojo.recensione.RecensioneDAO;
import it.unirc.pwm.biblioteca.pojo.recensione.RecensioneDAOFactory;
import it.unirc.pwm.biblioteca.pojo.utente.Utente;
import it.unirc.pwm.biblioteca.pojo.utente.UtenteDAOFactory;
import it.unirc.pwm.biblioteca.util.UserAware;

public class EliminaRecensione extends ActionSupport implements UserAware {

    private static final long serialVersionUID = 1L;
    private static final Logger LOGGER =
            LogManager.getLogger(EliminaRecensione.class);

    private Utente utente;

    private Integer idRecensione;

    @Override
    public String execute() {
    	
    	 LOGGER.info("EliminaRecensione avviata. idRecensione={}", idRecensione);
        try {
            if (idRecensione == null) {
                addActionError("Recensione non valida.");
                return ERROR;
            }

            RecensioneDAO recensioneDAO = RecensioneDAOFactory.getDAO();
            Recensione recensione = recensioneDAO.getRecensioneById(idRecensione);
            
            LOGGER.info("Recensione trovata: {}", recensione != null);

            if (recensione == null) {
                addActionError("Recensione non trovata.");
                return ERROR;
            }


            recensioneDAO.eliminaRecensione(recensione);
            
            LOGGER.info("Recensione {} eliminata", idRecensione);

            addActionMessage("Recensione eliminata correttamente.");
            return SUCCESS;

        } catch (Exception e) {
            LOGGER.error("Errore durante l'eliminazione della recensione", e);
            addActionError("Impossibile eliminare la recensione. Riprova più tardi.");
            return ERROR;
        }
    }

    public Integer getIdRecensione() {
        return idRecensione;
    }

    public void setIdRecensione(Integer idRecensione) {
        this.idRecensione = idRecensione;
    }

    @Override
    public void setUtente(Utente utente) {
        this.utente = utente;
    }


}
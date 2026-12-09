package it.unirc.pwm.biblioteca.action.privato;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.struts2.ActionSupport;


import it.unirc.pwm.biblioteca.pojo.recensione.Recensione;
import it.unirc.pwm.biblioteca.pojo.recensione.RecensioneDAO;
import it.unirc.pwm.biblioteca.pojo.recensione.RecensioneDAOFactory;
import it.unirc.pwm.biblioteca.pojo.utente.Utente;
import it.unirc.pwm.biblioteca.util.UserAware;

public class Recensioni extends ActionSupport implements UserAware {

    private static final long serialVersionUID = 1L;
    private static final Logger LOGGER = LogManager.getLogger(Recensioni.class);


    private Utente utente;
    
    // Output
    private List<Recensione> recensioni;
    
    

    @Override
    public String execute() {
        try {
        	
            
            
            
            LOGGER.info("Utente in sessione: id={}, email={}",
                    utente != null ? utente.getId() : null,
                    utente != null ? utente.getEmail() : null);
            

            RecensioneDAO recensioneDAO = RecensioneDAOFactory.getDAO();
            recensioni = recensioneDAO.getRecensioniByUtente(utente);
            

            return SUCCESS;

        } catch (Exception e) {
            LOGGER.error("Errore nel caricamento delle recensioni", e);
            addActionError("Impossibile caricare le recensioni. Riprova più tardi.");
            return ERROR;
        }
    }
    
   

    public List<Recensione> getRecensioni() { return recensioni; }

	@Override
	public void setUtente(Utente utente) {
		// TODO Auto-generated method stub
		this.utente = utente;
	}

	
    
}
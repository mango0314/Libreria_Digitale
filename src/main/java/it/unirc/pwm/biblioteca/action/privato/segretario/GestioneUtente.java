package it.unirc.pwm.biblioteca.action.privato.segretario;

import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.action.SessionAware;

import it.unirc.pwm.biblioteca.pojo.categoria.Categoria;
import it.unirc.pwm.biblioteca.pojo.categoria.CategoriaDAO;
import it.unirc.pwm.biblioteca.pojo.categoria.CategoriaDAOFactory;
import it.unirc.pwm.biblioteca.pojo.libro.Libro;
import it.unirc.pwm.biblioteca.pojo.libro.LibroDAO;
import it.unirc.pwm.biblioteca.pojo.libro.LibroDAOFactory;
import it.unirc.pwm.biblioteca.pojo.lingua.Lingua;
import it.unirc.pwm.biblioteca.pojo.lingua.LinguaDAO;
import it.unirc.pwm.biblioteca.pojo.lingua.LinguaDAOFactory;
import it.unirc.pwm.biblioteca.pojo.prestito.PrestitoDAO;
import it.unirc.pwm.biblioteca.pojo.prestito.Prestito;
import it.unirc.pwm.biblioteca.pojo.prestito.PrestitoDAOFactory;
import it.unirc.pwm.biblioteca.pojo.utente.Utente;
import it.unirc.pwm.biblioteca.pojo.utente.UtenteDAOFactory;
import it.unirc.pwm.biblioteca.util.UserAware;

public class GestioneUtente extends ActionSupport implements UserAware {

    private static final long serialVersionUID = 1L;
    private static final Logger LOGGER = LogManager.getLogger(Prestito.class);


    private Utente utente;
    private String memberId;
    
    // Output
    private List<Prestito> prestiti;
    private List<Categoria> categorie;
    private List<Lingua> lingue;
    private Utente utente_cercato;
    

    @Override
    public String execute() {
        try {
        	
        	if (memberId == null || memberId.trim().isEmpty()) {
        	    addActionError("Member ID mancante.");
        	    return INPUT;
        	}
        	
            
            
            
            LOGGER.info("Utente in sessione: id={}, email={}",
                    utente != null ? utente.getId() : null,
                    utente != null ? utente.getEmail() : null);
            

            PrestitoDAO prestitoDAO = PrestitoDAOFactory.getDAO();
            prestiti = prestitoDAO.getPrestitiByMemberId(memberId);
            
            utente_cercato = UtenteDAOFactory.getDAO().getUtenteByMember_Id(memberId);
            

            return SUCCESS;

        } catch (Exception e) {
            LOGGER.error("Errore nel caricamento dell'utente e dei prestiti", e);
            addActionError("Impossibile caricare l'utente e i prrestiti associati. Riprova più tardi.");
            return ERROR;
        }
    }
    
    public List<Categoria> getCategorie() {
        if (categorie == null) {
            categorie = CategoriaDAOFactory.getDAO().getCategorie();
        }
        return categorie;
    }

    public List<Lingua> getLingue() {
        if (lingue == null) {
            lingue = LinguaDAOFactory.getDAO().getLingue();
        }
        return lingue;
    }


    public List<Prestito> getPrestiti() { return prestiti; }

	@Override
	public void setUtente(Utente utente) {
		// TODO Auto-generated method stub
		this.utente = utente;
	}

	public String getMemberId() {
		return memberId;
	}

	public void setMemberId(String memberId) {
		this.memberId = memberId;
	}

	public Utente getUtente_cercato() {
		return utente_cercato;
	}

	public void setUtente_cercato(Utente utente_cercato) {
		this.utente_cercato = utente_cercato;
	}

	
    
}
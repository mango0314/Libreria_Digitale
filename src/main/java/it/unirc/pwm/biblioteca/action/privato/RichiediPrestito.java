package it.unirc.pwm.biblioteca.action.privato;



import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.struts2.ActionSupport;


import it.unirc.pwm.biblioteca.pojo.libro.Libro;
import it.unirc.pwm.biblioteca.pojo.libro.LibroDAOFactory;
import it.unirc.pwm.biblioteca.pojo.prestito.PrestitoDAOFactory;
import it.unirc.pwm.biblioteca.pojo.utente.Utente;
import it.unirc.pwm.biblioteca.util.UserAware;

public class RichiediPrestito extends ActionSupport implements UserAware {

    private static final long serialVersionUID = 1L;
    private static final Logger LOGGER = LogManager.getLogger(RichiediPrestito.class);

    private Utente utente;
    private int idLibro;

    @Override
    public void setUtente(Utente utente) {
        this.utente = utente;
    }
   

    @Override
    public String execute() {
        try {
            
            

            Libro libro = LibroDAOFactory.getDAO().getLibroById(idLibro);
            if (libro == null) {
                addActionError("Libro non trovato.");
                return ERROR;
            }

            
            
            if (!PrestitoDAOFactory.getDAO().richiediPrestito(libro, utente)) {
                addActionError("Impossibile registrare il prestito.");
                return ERROR;
            }

            return SUCCESS;
        } catch (Exception e) {
            LOGGER.error("Errore nella richiesta di prestito", e);
            addActionError("Errore durante la richiesta di prestito.");
            return ERROR;
        }
    }

    public int getIdLibro() { return idLibro; }
    public void setIdLibro(int idLibro) { this.idLibro = idLibro; }
}
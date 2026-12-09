package it.unirc.pwm.biblioteca.action.privato.segretario;



import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.struts2.ActionSupport;



import it.unirc.pwm.biblioteca.pojo.prestito.Prestito;
import it.unirc.pwm.biblioteca.pojo.prestito.PrestitoDAOFactory;
import it.unirc.pwm.biblioteca.pojo.utente.Utente;
import it.unirc.pwm.biblioteca.util.UserAware;

public class AccettaPrestito extends ActionSupport implements UserAware {

    private static final long serialVersionUID = 1L;
    private static final Logger LOGGER = LogManager.getLogger(AccettaPrestito.class);

    private Utente utente;
    private int prestitoId;
	 private String memberId;


    @Override
    public void setUtente(Utente utente) {
        this.utente = utente;
    }
   

    @Override
    public String execute() {
        try {
            
            

            Prestito prestito = PrestitoDAOFactory.getDAO().getPrestitoById(prestitoId);
            if (prestito == null) {
                addActionError("Prestito non trovato.");
                return ERROR;
            }

            
            
            if (!PrestitoDAOFactory.getDAO().accettaPrestito(prestito)) {
                addActionError("Impossibile accettare il prestito.");
                return ERROR;
            }

            return SUCCESS;
        } catch (Exception e) {
            LOGGER.error("Errore nell'accettazione di prestito", e);
            addActionError("Errore durante l'accettazione di prestito.");
            return ERROR;
        }
    }

    


	
	public String getMemberId() {
		return memberId;
	}


	public void setMemberId(String memberId) {
		this.memberId = memberId;
	}


	public int getPrestitoId() {
		return prestitoId;
	}


	public void setPrestitoId(int prestitoId) {
		this.prestitoId = prestitoId;
	}
}
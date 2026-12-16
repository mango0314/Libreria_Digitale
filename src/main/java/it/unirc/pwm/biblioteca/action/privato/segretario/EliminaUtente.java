package it.unirc.pwm.biblioteca.action.privato.segretario;


import org.apache.struts2.ActionSupport;

import it.unirc.pwm.biblioteca.pojo.utente.Utente;
import it.unirc.pwm.biblioteca.pojo.utente.UtenteDAO;
import it.unirc.pwm.biblioteca.pojo.utente.UtenteDAOFactory;
import it.unirc.pwm.biblioteca.util.UserAware;

public class EliminaUtente extends ActionSupport implements UserAware {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private Utente utente;

    private String memberId;

    

    @Override
    public String execute() {

        if (memberId == null || memberId.trim().isEmpty()) {
            addActionError("Member ID mancante.");
            return ERROR;
        }
        
        UtenteDAO utenteDAO = UtenteDAOFactory.getDAO();

        Utente u = utenteDAO.getUtenteByMember_Id(memberId);

        if (u == null) {
            addActionError("Utente non trovato.");
            return ERROR;
        }

        boolean eliminato = utenteDAO.eliminaUtente(u);

        if (eliminato) {
            addActionMessage("Utente eliminato correttamente.");
            return SUCCESS;
        } else {
            addActionError("Impossibile eliminare l'utente: "
                    + "ha prestiti in elaborazione o in corso.");
            return ERROR;
        }
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

	@Override
	public void setUtente(Utente utente) {
		// TODO Auto-generated method stub
		this.utente = utente;
	}
}
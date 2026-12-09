package it.unirc.pwm.biblioteca.action.privato.segretario;



import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.struts2.ActionSupport;


import it.unirc.pwm.biblioteca.pojo.libro.Libro;
import it.unirc.pwm.biblioteca.pojo.libro.LibroDAOFactory;
import it.unirc.pwm.biblioteca.pojo.prestito.Prestito;
import it.unirc.pwm.biblioteca.pojo.prestito.PrestitoDAOFactory;
import it.unirc.pwm.biblioteca.pojo.utente.Utente;
import it.unirc.pwm.biblioteca.util.UserAware;

public class Restituito extends ActionSupport implements UserAware {

	private static final long serialVersionUID = 1L;
	private static final Logger LOGGER = LogManager.getLogger(Restituito.class);

	private Utente utente;
	private int libroId;
	private int prestitoId;
	 private String memberId;

	@Override
	public void setUtente(Utente utente) {
		this.utente = utente;
	}


	@Override
	public String execute() {
		try {



			Libro libro = LibroDAOFactory.getDAO().getLibroById(libroId);
			if (libro == null) {
				addActionError("Libro non trovato.");
				return ERROR;
			}

			Prestito prestito = PrestitoDAOFactory.getDAO().getPrestitoById(prestitoId);
			if (prestito == null) {
				addActionError("Prestito non trovato.");
				return ERROR;
			}



			if (!PrestitoDAOFactory.getDAO().Restituito(prestito, libro)) {
				addActionError("Impossibile restituire il libro.");
				return ERROR;
			}

			return SUCCESS;
		} catch (Exception e) {
			LOGGER.error("Errore nella restituzione del libro", e);
			addActionError("Errore durante la restituzione del libro.");
			return ERROR;
		}
	}

	public int getLibroId() { return libroId; }
	public void setLibroId(int libroId) { this.libroId = libroId; }


	public int getPrestitoId() {
		return prestitoId;
	}


	public void setPrestitoId(int prestitoId) {
		this.prestitoId = prestitoId;
	}


	public String getMemberId() {
		return memberId;
	}


	public void setMemberId(String memberId) {
		this.memberId = memberId;
	}
}
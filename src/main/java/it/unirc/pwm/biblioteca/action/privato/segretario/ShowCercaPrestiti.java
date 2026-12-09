package it.unirc.pwm.biblioteca.action.privato.segretario;

import org.apache.struts2.ActionSupport;

import it.unirc.pwm.biblioteca.pojo.utente.Utente;
import it.unirc.pwm.biblioteca.util.UserAware;

public class ShowCercaPrestiti extends ActionSupport implements UserAware {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Utente utente;

	public String execute() { return SUCCESS; }

	@Override
	public void setUtente(Utente utente) {
		// TODO Auto-generated method stubù
		this.utente = utente;

	}
}

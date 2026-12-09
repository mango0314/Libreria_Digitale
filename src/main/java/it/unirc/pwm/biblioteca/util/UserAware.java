package it.unirc.pwm.biblioteca.util;

import it.unirc.pwm.biblioteca.pojo.utente.Utente;

public interface UserAware {
	// ecco il metodo messo a disposizione dell'interfaccia per fare avere l'utente alla Action
	public void setUtente(Utente utente);
}

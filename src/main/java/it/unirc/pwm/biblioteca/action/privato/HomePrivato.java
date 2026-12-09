package it.unirc.pwm.biblioteca.action.privato;

import java.util.Map;

import org.apache.struts2.action.SessionAware;

import org.apache.struts2.ActionSupport;


import it.unirc.pwm.biblioteca.pojo.utente.Utente;
import it.unirc.pwm.biblioteca.util.UserAware;


public class HomePrivato extends ActionSupport implements UserAware {
	
    private Utente utente;


    private static final long serialVersionUID = 1L;

   
   

    @Override
    public String execute() {
       
        return SUCCESS;
    }

    public Utente getUtente() {
        return utente;
    }

	@Override
	public void setUtente(Utente utente) {
		// TODO Auto-generated method stub
		this.utente = utente;
	}

    
	
}
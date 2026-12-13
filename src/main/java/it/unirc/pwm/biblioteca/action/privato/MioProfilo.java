package it.unirc.pwm.biblioteca.action.privato;

import org.apache.struts2.ActionSupport;

import it.unirc.pwm.biblioteca.pojo.utente.Utente;
import it.unirc.pwm.biblioteca.util.UserAware;

public class MioProfilo extends ActionSupport implements UserAware {

    private static final long serialVersionUID = 1L;

    private Utente utente;

    @Override
    public String execute() {
        if (utente == null) {
            return LOGIN;
        }
        return SUCCESS;
    }

    public Utente getUtente() {
        return utente;
    }

    @Override
    public void setUtente(Utente utente) {
        this.utente = utente;
    }
}

package it.unirc.pwm.biblioteca.action.privato;

import org.apache.struts2.ActionSupport;
import org.apache.struts2.ModelDriven;

import it.unirc.pwm.biblioteca.pojo.utente.Utente;
import it.unirc.pwm.biblioteca.util.UserAware;

public class MioProfilo extends ActionSupport
        implements ModelDriven<Utente>, UserAware {

    private static final long serialVersionUID = 1L;

    private Utente utente;

    @Override
    public Utente getModel() {
        return utente;
    }

    @Override
    public String execute() {
        if (utente == null) {
            return LOGIN;
        }

        return SUCCESS;
    }

    @Override
    public void setUtente(Utente utente) {
        this.utente = utente;
    }
}
package it.unirc.pwm.biblioteca.action;

import java.util.Map;

import org.apache.struts2.action.SessionAware;

import org.apache.struts2.ActionSupport;

import it.unirc.pwm.biblioteca.pojo.utente.UtenteDAOFactory;
import it.unirc.pwm.biblioteca.pojo.utente.Utente;

public class Login extends ActionSupport implements SessionAware {

    private static final long serialVersionUID = 1L;

    private String email;
    private String password;

    private Map<String, Object> session;

    @Override
    public String execute() {
        Utente utente = UtenteDAOFactory.getDAO().loginHQL(email, password);

        if (utente == null) {
            addActionError("Credenziali non valide");
            return INPUT;
        }

        session.put("user", utente);
        return SUCCESS;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public void withSession(Map<String, Object> session) {
        this.session = session;
    }
}
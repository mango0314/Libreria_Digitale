package it.unirc.pwm.biblioteca.action.privato;

import java.util.Map;

import org.apache.struts2.action.SessionAware;
import org.apache.struts2.ActionSupport;

public class Logout extends ActionSupport implements SessionAware {

    private static final long serialVersionUID = 1L;

    private Map<String, Object> session;

    @Override
    public String execute() {
        if (session != null) {
            session.clear();
        }

        return SUCCESS;
    }

    @Override
    public void withSession(Map<String, Object> session) {
        this.session = session;
    }
}
package it.unirc.pwm.biblioteca.util;

import java.util.Map;

import org.apache.struts2.ActionInvocation;
import org.apache.struts2.action.Action;
import org.apache.struts2.interceptor.Interceptor;

import it.unirc.pwm.biblioteca.pojo.utente.Utente;

public class SegretarioInterceptor implements Interceptor {

    private static final long serialVersionUID = 1L;

    public void init() {}
    public void destroy() {}

    public String intercept(ActionInvocation invocation) throws Exception {
        Map<String, Object> session = invocation.getInvocationContext().getSession();
        Utente utente = (Utente) session.get("user");

        if (utente == null) {
            return Action.LOGIN;
        }
        if (!utente.isSegretario()) {
            return "nonAutorizzato";
        }
        return invocation.invoke();
    }
}
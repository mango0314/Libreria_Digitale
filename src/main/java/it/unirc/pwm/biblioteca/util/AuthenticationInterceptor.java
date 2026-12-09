package it.unirc.pwm.biblioteca.util;

import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.struts2.ActionInvocation;
import org.apache.struts2.action.Action;
import org.apache.struts2.interceptor.Interceptor;




import it.unirc.pwm.biblioteca.pojo.utente.Utente;


public class AuthenticationInterceptor implements Interceptor {

	private static final long serialVersionUID = 1L;
	
	private static final Logger logger = LogManager.getLogger("Interceptor");

	public void destroy() {
	}
	public void init() {
	}

	public String intercept( ActionInvocation actionInvocation ) throws Exception {
		Map<String, Object> session = actionInvocation.getInvocationContext().getSession();
		logger.info("Autenticazione avviata!");
		
		Utente utente = (Utente) session.get( "user" );
		
		if (utente == null) {
		    return Action.LOGIN;
		} 
		// posso avere diverso action che hanno bisogno di sapere cose diverse, ad esempio le action dell'area studente
		// devono sapere cose diverse dall'area insegnanti. Invece di fargli recuperare le informazioni necessarie dal database
		// faccio in modo di fargliele trovare già caricate
		// Qui ho l'esempio di una singola Action che ha bisogno dello studente per funzionare e lo faccio attraverso un'interfeccia
		// che si chiama come l'infomazione che voglio seguito da Aware.
		// è l'esempio emblematico di interfaccia in cui c'è un contratto dove: la action che ha bisogno dell'informazione implementa l'interfaccia UserAware
		// e per averlo allora è necessario che l'interfaccia UserAware abbia a disposizione un metodo setUser da utilizzare per dargli l'informazione
		// BARZELLETTA SANT'ANTONIO (se vuoi vincere almeno compralo il biglietto)
		else {
		    Action action = ( Action ) actionInvocation.getAction();
		    
		    if (action instanceof UserAware) {
		        ((UserAware)action).setUtente(utente);
		    }
		    
		    
		    // dopo che finisco con la logica passo al prossimo interceptor o alla action se sono l'ultimo
		    return actionInvocation.invoke();
		    // se ci fosse postprocessing non avrei return ma solo actionInvocation.invoke() e dopo verrà eseguito il codice un a volta intercettata la risposta
		}
	}
}

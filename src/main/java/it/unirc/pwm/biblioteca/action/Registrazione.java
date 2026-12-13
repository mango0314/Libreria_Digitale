package it.unirc.pwm.biblioteca.action;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.ModelDriven;

import it.unirc.pwm.biblioteca.pojo.utente.Utente;
import it.unirc.pwm.biblioteca.pojo.utente.UtenteDAOFactory;

public class Registrazione extends ActionSupport implements ModelDriven<Utente> {

    private static final long serialVersionUID = 1L;
    private static final Logger LOGGER = LogManager.getLogger(Registrazione.class);

    private Utente utente= new Utente();
    private String passwordConferma;
    private String memberId;
    
    @Override
	public Utente getModel() {
		return utente;
	}

    @Override
    public String execute() {

        LOGGER.info("=== INIZIO REGISTRAZIONE ===");

        if (utente == null) {
            LOGGER.warn("Oggetto utente nullo: Struts non ha popolato il model.");
            addActionError(getText("registration.error"));
            return INPUT;
        }

        String email = utente.getEmail() == null
                ? null
                : utente.getEmail().trim().toLowerCase();

        String password = utente.getPassword();

        LOGGER.info("Dati ricevuti:");
        LOGGER.info("Nome: {}", utente.getNome());
        LOGGER.info("Cognome: {}", utente.getCognome());
        LOGGER.info("Data nascita: {}", utente.getDataNascita());
        LOGGER.info("Telefono: {}", utente.getTelefono());
        LOGGER.info("Email: {}", email);
        LOGGER.info("Password presente: {}", password != null && !password.isEmpty());
        LOGGER.info("Conferma password presente: {}",
                passwordConferma != null && !passwordConferma.isEmpty());

        if (isBlank(utente.getNome())
                || isBlank(utente.getCognome())
                || utente.getDataNascita() == null
                || isBlank(email)
                || isBlank(password)
                || isBlank(passwordConferma)) {

            LOGGER.warn("Almeno un campo obbligatorio è vuoto o non valido.");
            addActionError(getText("registration.error"));
            return INPUT;
        }

        if (!password.equals(passwordConferma)) {
            LOGGER.warn("Le password non coincidono.");
            addFieldError("passwordConferma", getText("passwordConferma.match"));
            return INPUT;
        }

        LOGGER.info("Password e conferma coincidono.");

        try {
            LOGGER.info("Controllo email duplicata per: {}", email);

            boolean emailGiaPresente =
                    UtenteDAOFactory.getDAO().getUtenteByEmail(email);

            LOGGER.info("Esito controllo email duplicata: {}", emailGiaPresente);

            if (emailGiaPresente) {
                LOGGER.warn("Email già registrata: {}", email);
                addFieldError("email", getText("email.duplicate"));
                return INPUT;
            }

            utente.setEmail(email);

            LOGGER.info("Tentativo di registrazione dell'utente: {}", email);
            LOGGER.info("Member id prima del salvataggio: {}", utente.getMemberId());

            memberId = UtenteDAOFactory.getDAO().registra(utente);

            LOGGER.info("Registrazione completata. Member id generato: {}", memberId);

            addActionMessage(
                getText("registration.success", new String[] { memberId })
            );

            LOGGER.info("=== FINE REGISTRAZIONE: SUCCESS ===");
            return SUCCESS;

        } catch (Exception e) {
            LOGGER.error("=== ERRORE DURANTE LA REGISTRAZIONE ===", e);
            addActionError(getText("registration.error"));
            return INPUT;
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public Utente getUtente() {
        return utente;
    }

    public void setUtente(Utente utente) {
        this.utente = utente;
    }

    public String getPasswordConferma() {
        return passwordConferma;
    }

    public void setPasswordConferma(String passwordConferma) {
        this.passwordConferma = passwordConferma;
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

	
}
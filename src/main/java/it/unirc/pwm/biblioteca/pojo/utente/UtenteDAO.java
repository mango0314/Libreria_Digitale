package it.unirc.pwm.biblioteca.pojo.utente;

import java.util.List;

public interface UtenteDAO {
	public Utente getUtente(Utente u);
	public Utente getUtenteById(int id);
	public Utente getUtenteByMember_Id(String memberId);
	public boolean getUtenteByEmail(String email);
	public Utente loginHQL(String email, String password);
	public String registra(Utente u);
	public List<Utente> cercaUtente(String parola);
	public List<Utente> getUtenti();
	public boolean salvaUtente(Utente u);
	public boolean eliminaUtente(Utente u);
	public boolean modificaUtente(Utente u);
}

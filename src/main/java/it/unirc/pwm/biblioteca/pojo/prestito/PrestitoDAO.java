package it.unirc.pwm.biblioteca.pojo.prestito;

import java.util.List;

import it.unirc.pwm.biblioteca.pojo.libro.Libro;
import it.unirc.pwm.biblioteca.pojo.utente.Utente;

public interface PrestitoDAO {
	public Prestito getPrestito(Prestito p);
	public Prestito getPrestitoById(int id);
	public List<Prestito> getPrestitiByUtente(Utente u);
	public List<Prestito> getPrestitiByLibro(Libro l);
	public List<Prestito> getPrestitiByMemberId(String memberId);
	public List<Prestito> getPrestiti();
	public boolean accettaPrestito(Prestito p);
	public boolean Restituito(Prestito p, Libro l);
	public boolean richiediPrestito(Libro libro, Utente utente);
	public boolean salvaPrestito(Prestito p);
	public boolean eliminaPrestito(Prestito p);
	public boolean modificaPrestito(Prestito p);
}

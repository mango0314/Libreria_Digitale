package it.unirc.pwm.biblioteca.pojo.recensione;

import java.util.List;

import it.unirc.pwm.biblioteca.pojo.libro.Libro;
import it.unirc.pwm.biblioteca.pojo.utente.Utente;

public interface RecensioneDAO {
	public Recensione getRecensione(Recensione r);
	public Recensione getRecensioneById(int id);
	public List<Recensione> getRecensioniByUtente(Utente u);
	public List<Recensione> getRecensioniByLibro(Libro l);
	public List<Recensione> getRecensioni();
	public boolean salvaRecensione(Recensione r);
	public boolean eliminaRecensione(Recensione r);
	public boolean modificaRecensione(Recensione r);
}

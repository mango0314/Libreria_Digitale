package it.unirc.pwm.biblioteca.pojo.autore;

import java.util.List;

public interface AutoreDAO {
	public Autore getAutore(Autore a);
	public Autore getAutoreById(int id);
	public Autore getAutoreByNomeCognome(String nome, String cognome);
	public List<Autore> cercaAutore(String parola);
	public List<Autore> getAutori();
	public boolean salvaAutore(Autore a);
	public boolean eliminaAutore(Autore a);
	public boolean modificaAutore(Autore a);
}

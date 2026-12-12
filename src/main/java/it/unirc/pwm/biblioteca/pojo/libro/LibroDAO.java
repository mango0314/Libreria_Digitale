package it.unirc.pwm.biblioteca.pojo.libro;

import java.util.List;

import it.unirc.pwm.biblioteca.pojo.categoria.Categoria;

public interface LibroDAO {
	public Libro getLibro(Libro l);
	public Libro getLibroById(int id);
	public Libro getLibroByIsbn(String isbn);
	public List<Libro> cercaLibroByTitolo(String titolo);
	public List<Libro> getLibri();
	public boolean hasPrestitoInCorso(Integer idLibro) ;
	public List<Libro> cercaLibriByCategoria(Categoria c);
	public List<Libro> cercaJSON(String titolo, String autore, Integer idCategoria, Integer idLingua);
	public List<Libro> cerca(String titolo, String autore, Integer idCategoria, Integer idLingua);
	public boolean salvaLibro(Libro l);
	public boolean eliminaLibro(Libro l);
	public boolean modificaLibro(Libro l);
}

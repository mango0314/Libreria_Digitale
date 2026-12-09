package it.unirc.pwm.biblioteca.pojo.categoria;

import java.util.List;


public interface CategoriaDAO {
	public Categoria getCategoria(Categoria c);
	public Categoria getCategoriaById(int id);
	public List<Categoria> getCategorie();
	public boolean salvaCategoria(Categoria c);

}

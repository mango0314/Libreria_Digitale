package it.unirc.pwm.biblioteca.pojo.editore;

import java.util.List;


public interface EditoreDAO {
	public Editore getEditore(Editore e);
	public Editore getEditoreById(int id);
	public List<Editore> getEditori();
}

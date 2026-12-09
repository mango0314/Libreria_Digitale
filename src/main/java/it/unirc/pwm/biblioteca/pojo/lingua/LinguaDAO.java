package it.unirc.pwm.biblioteca.pojo.lingua;

import java.util.List;


public interface LinguaDAO {
	public Lingua getLingua(Lingua c);
	public Lingua getLinguaById(int id);
	public List<Lingua> getLingue();
}

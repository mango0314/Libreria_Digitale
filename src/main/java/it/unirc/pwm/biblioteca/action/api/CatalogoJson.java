package it.unirc.pwm.biblioteca.action.api;

import java.util.List;

import org.apache.struts2.ActionSupport;

import it.unirc.pwm.biblioteca.pojo.libro.Libro;
import it.unirc.pwm.biblioteca.pojo.libro.LibroDAOFactory;

public class CatalogoJson extends ActionSupport { 
	
	private static final long serialVersionUID = 1L; 
	private List <Libro> libri;

    @Override
    public String execute() {
        
        libri = LibroDAOFactory.getDAO().getLibri();
        return SUCCESS;
    }

    // Ogni proprietà con un getter pubblico viene serializzata in JSON da Struts
    public List<Libro> getLibri() {
        return libri;
    }

}

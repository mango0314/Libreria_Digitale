package it.unirc.pwm.biblioteca.action.privato.segretario;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.biblioteca.pojo.categoria.Categoria;
import it.unirc.pwm.biblioteca.pojo.categoria.CategoriaDAOFactory;
import it.unirc.pwm.biblioteca.pojo.libro.Libro;
import it.unirc.pwm.biblioteca.pojo.libro.LibroDAOFactory;
import it.unirc.pwm.biblioteca.pojo.utente.Utente;
import it.unirc.pwm.biblioteca.util.UserAware;



public class ModificaLibro extends ActionSupport implements UserAware {

	private static final long serialVersionUID = 1L;
    private static final Logger LOGGER = LogManager.getLogger(GestioneLibri.class);

    
    private Utente utente;

    

    private Integer idLibro;
    private String titolo;
    private String descrizione;
    private Boolean disponibilita;
    private Integer idCategoria;
    
    @Override
    public void setUtente(Utente utente) {
        this.utente = utente;
    }

  

    @Override
    public String execute() {

       

        if (utente == null || !utente.isSegretario()) {
            addActionError("Non hai i permessi per modificare un libro.");
            return ERROR;
        }

        if (idLibro == null) {
            addActionError("Libro non selezionato.");
            return ERROR;
        }

        Libro libro = LibroDAOFactory.getDAO().getLibroById(idLibro);

        if (libro == null) {
            addActionError("Il libro selezionato non esiste.");
            return ERROR;
        }

        // Titolo: modifica solo se è stato inviato e non è vuoto
        if (titolo != null && !titolo.trim().isEmpty()) {
            libro.setTitolo(titolo.trim());
        }

        // Descrizione: modifica solo se è stata inviata
        if (descrizione != null) {
            libro.setDescrizione(descrizione.trim());
        }

        // Disponibilità: modifica solo se è stata inviata
        if (disponibilita != null) {
            libro.setDisponibilita(disponibilita);
        }

        // Categoria: modifica solo se è stata selezionata
        if (idCategoria != null && idCategoria > 0) {
            Categoria categoria = CategoriaDAOFactory.getDAO().getCategoriaById(idCategoria);

            if (categoria == null) {
            	 addActionError("La categoria selezionata non esiste.");
                 return ERROR;
            }
            libro.setCategoria(categoria);
        }

        boolean aggiornato = LibroDAOFactory.getDAO().modificaLibro(libro);

        if (!aggiornato) {
            addActionError("Errore durante la modifica del libro.");
            return ERROR;
        }

        addActionMessage("Libro modificato correttamente.");
        return SUCCESS;
    }

    

    public Integer getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(Integer idLibro) {
        this.idLibro = idLibro;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public Boolean getDisponibilita() {
        return disponibilita;
    }

    public void setDisponibilita(Boolean disponibilita) {
        this.disponibilita = disponibilita;
    }

    public Integer getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Integer idCategoria) {
        this.idCategoria = idCategoria;
    }

	
}
package it.unirc.pwm.biblioteca.action.privato.segretario;

import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.HashSet;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.biblioteca.pojo.autore.Autore;
import it.unirc.pwm.biblioteca.pojo.autore.AutoreDAOFactory;
import it.unirc.pwm.biblioteca.pojo.categoria.Categoria;
import it.unirc.pwm.biblioteca.pojo.categoria.CategoriaDAOFactory;
import it.unirc.pwm.biblioteca.pojo.editore.Editore;
import it.unirc.pwm.biblioteca.pojo.editore.EditoreDAOFactory;
import it.unirc.pwm.biblioteca.pojo.libro.Libro;
import it.unirc.pwm.biblioteca.pojo.libro.LibroDAOFactory;
import it.unirc.pwm.biblioteca.pojo.lingua.Lingua;
import it.unirc.pwm.biblioteca.pojo.lingua.LinguaDAOFactory;
import it.unirc.pwm.biblioteca.pojo.utente.Utente;
import it.unirc.pwm.biblioteca.util.UserAware;

public class AggiungiLibro extends ActionSupport implements UserAware {

    private static final long serialVersionUID = 1L;
    private static final Logger LOGGER = LogManager.getLogger(AggiungiLibro.class);

    private Utente utente;

    private Libro libro;

    private String dataPubblicazione;
    private String nuovoAutoreDataNascita;

    private Integer idCategoria;
    private Integer idLingua;
    private Integer idEditore;
    private Integer[] idAutori;

    private String nuovoAutoreNome;
    private String nuovoAutoreCognome;
    private String nuovoAutoreBiografia;

    // Risultati delle conversioni, calcolati in validate()
    private Date dataPubblicazioneSql;
    private Date dataNascitaSql;
    private boolean nuovoAutorePresente;

    @Override
    public void setUtente(Utente utente) {
        this.utente = utente;
    }

    @Override
    public void validate() {

        // Formato della data di pubblicazione
        if (dataPubblicazione != null && !dataPubblicazione.isBlank()) {
            try {
                dataPubblicazioneSql =
                        Date.valueOf(LocalDate.parse(dataPubblicazione));
            } catch (DateTimeParseException e) {
                addFieldError("dataPubblicazione",
                        "Inserisci una data di pubblicazione valida.");
            }
        }

        // Coerenza del blocco nuovo autore: nome e cognome insieme
        boolean nomePresente = nuovoAutoreNome != null
                && !nuovoAutoreNome.trim().isEmpty();
        boolean cognomePresente = nuovoAutoreCognome != null
                && !nuovoAutoreCognome.trim().isEmpty();

        nuovoAutorePresente = nomePresente && cognomePresente;

        if (nomePresente != cognomePresente) {
            addFieldError("nuovoAutoreNome",
                    "Per il nuovo autore inserisci sia nome sia cognome.");
        }

        // Formato della data di nascita, solo se il nuovo autore è compilato
        if (nuovoAutorePresente
                && nuovoAutoreDataNascita != null
                && !nuovoAutoreDataNascita.isBlank()) {
            try {
                dataNascitaSql =
                        Date.valueOf(LocalDate.parse(nuovoAutoreDataNascita));
            } catch (DateTimeParseException e) {
                addFieldError("nuovoAutoreDataNascita",
                        "Inserisci una data di nascita valida.");
            }
        }
    }

    @Override
    public String execute() {

        // ISBN duplicato
        Libro libroEsistente = LibroDAOFactory.getDAO()
                .getLibroByIsbn(libro.getIsbn().trim());

        if (libroEsistente != null) {
            addActionError("Esiste già un libro con questo ISBN.");
            return ERROR;
        }

        // Relazioni del libro
        Categoria categoria = CategoriaDAOFactory.getDAO()
                .getCategoriaById(idCategoria);

        Lingua lingua = LinguaDAOFactory.getDAO()
                .getLinguaById(idLingua);

        Editore editore = EditoreDAOFactory.getDAO()
                .getEditoreById(idEditore);

        if (categoria == null) {
            addActionError("La categoria selezionata non è valida.");
            return ERROR;
        }

        if (lingua == null) {
            addActionError("La lingua selezionata non è valida.");
            return ERROR;
        }

        if (editore == null) {
            addActionError("L'editore selezionato non è valido.");
            return ERROR;
        }

        libro.setCategoria(categoria);
        libro.setLingua(lingua);
        libro.setEditore(editore);

        // Data già convertita in validate()
        libro.setDataPubblicazione(dataPubblicazioneSql);

        // Disponibilità iniziale
        libro.setDisponibilita(true);

        // Autori
        libro.setAutores(new HashSet<>());

        // Autori già esistenti selezionati nel modal
        if (idAutori != null) {
            for (Integer idAutore : idAutori) {

                Autore autore = AutoreDAOFactory.getDAO()
                        .getAutoreById(idAutore);

                if (autore != null) {
                    libro.getAutores().add(autore);
                }
            }
        }

        // Nuovo autore, se inserito
        if (nuovoAutorePresente) {

            Autore autoreEsistente = AutoreDAOFactory.getDAO()
                    .getAutoreByNomeCognome(
                            nuovoAutoreNome.trim(),
                            nuovoAutoreCognome.trim()
                    );

            Autore autore;

            if (autoreEsistente != null) {
                autore = autoreEsistente;

            } else {
                autore = new Autore();
                autore.setNome(nuovoAutoreNome.trim());
                autore.setCognome(nuovoAutoreCognome.trim());
                autore.setBiografia(nuovoAutoreBiografia);

                // Data di nascita già convertita in validate()
                autore.setDataNascita(dataNascitaSql);

                boolean autoreSalvato = AutoreDAOFactory.getDAO()
                        .salvaAutore(autore);

                if (!autoreSalvato) {
                    addActionError(
                            "Errore durante il salvataggio del nuovo autore.");
                    return ERROR;
                }
            }

            libro.getAutores().add(autore);
        }

        // Salvataggio del libro
        boolean libroSalvato = LibroDAOFactory.getDAO().salvaLibro(libro);

        if (!libroSalvato) {
            addActionError("Errore durante il salvataggio del libro.");
            return ERROR;
        }

        LOGGER.info("Libro aggiunto correttamente. titolo={}",
                libro.getTitolo());

        addActionMessage("Libro aggiunto correttamente.");
        return SUCCESS;
    }

    // Getter e setter

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public String getDataPubblicazione() {
        return dataPubblicazione;
    }

    public void setDataPubblicazione(String dataPubblicazione) {
        this.dataPubblicazione = dataPubblicazione;
    }

    public Integer getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Integer idCategoria) {
        this.idCategoria = idCategoria;
    }

    public Integer getIdLingua() {
        return idLingua;
    }

    public void setIdLingua(Integer idLingua) {
        this.idLingua = idLingua;
    }

    public Integer getIdEditore() {
        return idEditore;
    }

    public void setIdEditore(Integer idEditore) {
        this.idEditore = idEditore;
    }

    public Integer[] getIdAutori() {
        return idAutori;
    }

    public void setIdAutori(Integer[] idAutori) {
        this.idAutori = idAutori;
    }

    public String getNuovoAutoreNome() {
        return nuovoAutoreNome;
    }

    public void setNuovoAutoreNome(String nuovoAutoreNome) {
        this.nuovoAutoreNome = nuovoAutoreNome;
    }

    public String getNuovoAutoreCognome() {
        return nuovoAutoreCognome;
    }

    public void setNuovoAutoreCognome(String nuovoAutoreCognome) {
        this.nuovoAutoreCognome = nuovoAutoreCognome;
    }

    public String getNuovoAutoreDataNascita() {
        return nuovoAutoreDataNascita;
    }

    public void setNuovoAutoreDataNascita(String nuovoAutoreDataNascita) {
        this.nuovoAutoreDataNascita = nuovoAutoreDataNascita;
    }

    public String getNuovoAutoreBiografia() {
        return nuovoAutoreBiografia;
    }

    public void setNuovoAutoreBiografia(String nuovoAutoreBiografia) {
        this.nuovoAutoreBiografia = nuovoAutoreBiografia;
    }
}
package it.unirc.pwm.biblioteca.action.privato.segretario;

import java.util.ArrayList;
import java.util.List;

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
import it.unirc.pwm.biblioteca.pojo.libro.LibroDAO;
import it.unirc.pwm.biblioteca.pojo.libro.LibroDAOFactory;
import it.unirc.pwm.biblioteca.pojo.lingua.Lingua;
import it.unirc.pwm.biblioteca.pojo.lingua.LinguaDAOFactory;
import it.unirc.pwm.biblioteca.pojo.utente.Utente;
import it.unirc.pwm.biblioteca.util.UserAware;

public class GestioneLibri extends ActionSupport implements UserAware {

    private static final long serialVersionUID = 1L;
    private static final Logger LOGGER = LogManager.getLogger(GestioneLibri.class);

    private Utente utente;

    // Input (tutti facoltativi)
    private String titolo;
    private String nomeAutore;
    private Integer idCategoria;
    private Integer idLingua;

    // Output
    private List<Libro> libri;
    private List<Categoria> categorie;
    private List<Lingua> lingue;
    private List<Editore> editori;
    private List<Autore> autori;

    // ID dei libri con prestito attivo o in elaborazione
    private List<Integer> libriConPrestitoInCorso;

    @Override
    public void setUtente(Utente utente) {
        this.utente = utente;
    }

    @Override
    public String execute() {
        try {
            LibroDAO libroDAO = LibroDAOFactory.getDAO();

            libri = libroDAO.cerca(titolo, nomeAutore, idCategoria, idLingua);

            libriConPrestitoInCorso = new ArrayList<>();

            for (Libro libro : libri) {
                if (libroDAO.hasPrestitoInCorso(libro.getId())) {
                    libriConPrestitoInCorso.add(libro.getId());
                }
            }

            LOGGER.info("FILTRI -> titolo={}, nomeAutore={}, idCategoria={}, idLingua={}",
                    titolo, nomeAutore, idCategoria, idLingua);

            LOGGER.info("Libri trovati: {}", libri.size());
            LOGGER.info("Libri con prestito attivo o in elaborazione: {}",
                    libriConPrestitoInCorso.size());

            return SUCCESS;

        } catch (Exception e) {
            LOGGER.error("Errore nel caricamento del catalogo", e);
            addActionError("Impossibile caricare il catalogo. Riprova più tardi.");
            return ERROR;
        }
    }

    public List<Categoria> getCategorie() {
        if (categorie == null) {
            categorie = CategoriaDAOFactory.getDAO().getCategorie();
        }
        return categorie;
    }

    public List<Lingua> getLingue() {
        if (lingue == null) {
            lingue = LinguaDAOFactory.getDAO().getLingue();
        }
        return lingue;
    }

    public boolean isRicercaAttiva() {
        return (titolo != null && !titolo.isBlank())
            || (nomeAutore != null && !nomeAutore.isBlank())
            || idCategoria != null
            || idLingua != null;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public String getNomeAutore() {
        return nomeAutore;
    }

    public void setNomeAutore(String nomeAutore) {
        this.nomeAutore = nomeAutore;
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

    public List<Libro> getLibri() {
        return libri;
    }

    public List<Integer> getLibriConPrestitoInCorso() {
        return libriConPrestitoInCorso;
    }

    public void setLibriConPrestitoInCorso(List<Integer> libriConPrestitoInCorso) {
        this.libriConPrestitoInCorso = libriConPrestitoInCorso;
    }

    public List<Editore> getEditori() {
        if (editori == null) {
            editori = EditoreDAOFactory.getDAO().getEditori();
        }
        return editori;
    }
	public void setEditori(List<Editore> editori) {
		this.editori = editori;
	}

	public List<Autore> getAutori() {
		if (autori == null) {
            autori = AutoreDAOFactory.getDAO().getAutori();
        }
		return autori;
	}

	public void setAutori(List<Autore> autori) {
		this.autori = autori;
	}
}
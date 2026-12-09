package it.unirc.pwm.biblioteca.action.privato;

import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.action.SessionAware;

import it.unirc.pwm.biblioteca.pojo.categoria.Categoria;
import it.unirc.pwm.biblioteca.pojo.categoria.CategoriaDAO;
import it.unirc.pwm.biblioteca.pojo.categoria.CategoriaDAOFactory;
import it.unirc.pwm.biblioteca.pojo.libro.Libro;
import it.unirc.pwm.biblioteca.pojo.libro.LibroDAO;
import it.unirc.pwm.biblioteca.pojo.libro.LibroDAOFactory;
import it.unirc.pwm.biblioteca.pojo.lingua.Lingua;
import it.unirc.pwm.biblioteca.pojo.lingua.LinguaDAO;
import it.unirc.pwm.biblioteca.pojo.lingua.LinguaDAOFactory;
import it.unirc.pwm.biblioteca.pojo.utente.Utente;
import it.unirc.pwm.biblioteca.util.UserAware;

public class Catalogo extends ActionSupport implements UserAware {

    private static final long serialVersionUID = 1L;
    private static final Logger LOGGER = LogManager.getLogger(Catalogo.class);

    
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
    
    @Override
    public void setUtente(Utente utente) {
        this.utente = utente;
    }
   
    

    @Override
    public String execute() {
        try {
        	
        	
            

            LibroDAO libroDAO = LibroDAOFactory.getDAO();
            libri = libroDAO.cerca(titolo, nomeAutore, idCategoria, idLingua);
            
            LOGGER.info("FILTRI -> titolo={}, nomeAutore={}, idCategoria={}, idLingua={}",
                    titolo, nomeAutore, idCategoria, idLingua);
            System.out.println("FILTRI -> nomeAutore=" + nomeAutore + ", idLingua=" + idLingua);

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

    // Usato dalla JSP per Reset e messaggio "nessun risultato"
    public boolean isRicercaAttiva() {
        return (titolo != null && !titolo.isBlank())
            || (nomeAutore != null && !nomeAutore.isBlank())
            || idCategoria != null
            || idLingua != null;
    }

    public String getTitolo() { return titolo; }
    public void setTitolo(String titolo) { this.titolo = titolo; }

    public String getNomeAutore() { return nomeAutore; }
    public void setNomeAutore(String nomeAutore) { this.nomeAutore = nomeAutore; }

    public Integer getIdCategoria() { return idCategoria; }
    public void setIdCategoria(Integer idCategoria) { this.idCategoria = idCategoria; }

    public Integer getIdLingua() { return idLingua; }
    public void setIdLingua(Integer idLingua) { this.idLingua = idLingua; }

    public List<Libro> getLibri() { return libri; }

	
    
}
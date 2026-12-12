package it.unirc.pwm.biblioteca.action.api;

import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.struts2.ActionSupport;

import it.unirc.pwm.biblioteca.dto.LibroDTO;
import it.unirc.pwm.biblioteca.pojo.libro.Libro;
import it.unirc.pwm.biblioteca.pojo.libro.LibroDAO;
import it.unirc.pwm.biblioteca.pojo.libro.LibroDAOFactory;

public class CatalogoJsonDTO extends ActionSupport {

    private static final long serialVersionUID = 1L;
    private static final Logger LOGGER = LogManager.getLogger(CatalogoJson.class);

    private String titolo;
    private String nomeAutore;
    private Integer idCategoria;
    private Integer idLingua;

    // Output: lista di DTO, non di entità Hibernate
    private ArrayList<LibroDTO> result;

    @Override
    public String execute() {
        result = new ArrayList<LibroDTO>();
        try {
            LibroDAO libroDAO = LibroDAOFactory.getDAO();
            List<Libro> trovati = libroDAO.cerca(titolo, nomeAutore, idCategoria, idLingua);

            if (trovati != null) {
                for (Libro l : trovati) {
                    result.add(LibroDTO.copiaDaLibro(l));
                }
            }

            LOGGER.info("API CatalogoJson -> titolo={}, nomeAutore={}, idCategoria={}, idLingua={}",
                    titolo, nomeAutore, idCategoria, idLingua);

            return SUCCESS;

        } catch (Exception e) {
            LOGGER.error("Errore API catalogo", e);
            addActionError("Impossibile caricare il catalogo.");
            return ERROR;
        }
    }

    public ArrayList<LibroDTO> getResult() { return result; }
    public void setResult(ArrayList<LibroDTO> result) { this.result = result; }

    public String getTitolo() { return titolo; }
    public void setTitolo(String titolo) { this.titolo = titolo; }

    public String getNomeAutore() { return nomeAutore; }
    public void setNomeAutore(String nomeAutore) { this.nomeAutore = nomeAutore; }

    public Integer getIdCategoria() { return idCategoria; }
    public void setIdCategoria(Integer idCategoria) { this.idCategoria = idCategoria; }

    public Integer getIdLingua() { return idLingua; }
    public void setIdLingua(Integer idLingua) { this.idLingua = idLingua; }
}
package it.unirc.pwm.biblioteca.dto;

import java.util.ArrayList;
import java.util.List;

import it.unirc.pwm.biblioteca.pojo.autore.Autore;
import it.unirc.pwm.biblioteca.pojo.libro.Libro;

public class LibroDTO {

    private Integer id;
    private String titolo;
    private String descrizione;
    private String dataPubblicazione;   // come String, più comoda per Android
    private Integer numeroPagine;
    private boolean disponibilita;
    private String isbn;

    private String lingua;
    private String editore;
    private String categoria;
    private List<String> autori;

    public LibroDTO() {
    }

    public static LibroDTO copiaDaLibro(Libro l) {
        LibroDTO dto = new LibroDTO();
        dto.id = l.getId();
        dto.titolo = l.getTitolo();
        dto.descrizione = l.getDescrizione();
        dto.dataPubblicazione = (l.getDataPubblicazione() != null)
                ? l.getDataPubblicazione().toString()
                : null;
        dto.numeroPagine = l.getNumeroPagine();
        dto.disponibilita = l.getDisponibilita();
        dto.isbn = l.getIsbn();

        if (l.getLingua() != null) {
            dto.lingua = l.getLingua().getNome();
        }
        if (l.getEditore() != null) {
            dto.editore = l.getEditore().getNome();
        }
        if (l.getCategoria() != null) {
            dto.categoria = l.getCategoria().getNome();
        }

        dto.autori = new ArrayList<String>();
        if (l.getAutores() != null) {
            for (Autore a : l.getAutores()) {
                dto.autori.add(a.getNome() + " " + a.getCognome());
            }
        }

        return dto;
    }

    public Integer getId() { return id; }
    public String getTitolo() { return titolo; }
    public String getDescrizione() { return descrizione; }
    public String getDataPubblicazione() { return dataPubblicazione; }
    public Integer getNumeroPagine() { return numeroPagine; }
    public boolean isDisponibilita() { return disponibilita; }
    public String getIsbn() { return isbn; }
    public String getLingua() { return lingua; }
    public String getEditore() { return editore; }
    public String getCategoria() { return categoria; }
    public List<String> getAutori() { return autori; }
}
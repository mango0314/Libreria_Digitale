package it.unirc.pwm.biblioteca.test;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import it.unirc.pwm.biblioteca.pojo.autore.Autore;
import it.unirc.pwm.biblioteca.pojo.libro.Libro;
import it.unirc.pwm.biblioteca.pojo.libro.LibroDAO;
import it.unirc.pwm.biblioteca.pojo.libro.LibroDAOFactory;
import it.unirc.pwm.biblioteca.util.HibernateUtil;

public class Test {

    private static final Logger logger = LogManager.getLogger(Test.class);

    public static void main(String[] args) {
        logger.info("--- Avvio test recupero libri ---");

        try {
            // Recupero il DAO tramite Factory (pattern Factory + Singleton)
            LibroDAO libroDAO = LibroDAOFactory.getDAO();

            // 1. Test del metodo getLibri()
            logger.info("Chiamata a libroDAO.getLibri()...");
            List<Libro> libri = libroDAO.getLibri();

            if (libri == null || libri.isEmpty()) {
                logger.warn("Nessun libro trovato nel database!");
            } else {
                logger.info("Trovati " + libri.size() + " libri:");
                for (Libro l : libri) {
                    System.out.println("=========================================");
                    System.out.println("ID: " + l.getId() + " | ISBN: " + l.getIsbn());
                    System.out.println("Titolo: " + l.getTitolo());
                    System.out.println("Disponibile: " + l.getDisponibilita());

                    // Verifica caricamento relazioni Many-to-One (se non sono lazy dopo la chiusura della sessione)
                    if (l.getCategoria() != null) {
                        System.out.println("Categoria: " + l.getCategoria().getNome());
                    }
                    if (l.getEditore() != null) {
                        System.out.println("Editore: " + l.getEditore().getNome());
                    }
                    if (l.getLingua() != null) {
                        System.out.println("Lingua: " + l.getLingua().getNome());
                    }

                    // Verifica caricamento relazione Many-to-Many (autori)
                    if (l.getAutores() != null && !l.getAutores().isEmpty()) {
                        System.out.print("Autori: ");
                        for (Autore a : l.getAutores()) {
                            System.out.print(a.getNome() + " " + a.getCognome() + "; ");
                        }
                        System.out.println();
                    }
                }
            }

            // 2. Test della ricerca per titolo
            String filtro = "Malavoglia";
            logger.info("Chiamata a cercaLibroByTitolo(\"" + filtro + "\")...");
            List<Libro> filtrati = libroDAO.cercaLibroByTitolo(filtro);
            logger.info("Risultati trovati per '" + filtro + "': " + (filtrati != null ? filtrati.size() : 0));

        } catch (Exception e) {
            logger.error("Errore durante l'esecuzione del test DAO", e);
            e.printStackTrace();
        } finally {
            // Chiude la SessionFactory e termina il processo Java
            HibernateUtil.close();
            logger.info("--- Test terminato ---");
        }
    }
}
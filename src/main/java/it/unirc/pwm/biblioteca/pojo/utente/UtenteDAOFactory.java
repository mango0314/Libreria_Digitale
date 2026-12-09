package it.unirc.pwm.biblioteca.pojo.utente;


public class UtenteDAOFactory {

  private static UtenteDAO dao = null;
  
  private UtenteDAOFactory(){
  }
  
  public static synchronized UtenteDAO getDAO() { // centralizzo qui la scelta dell'operazione e basterà cambiare solo questa
    if ( dao == null ) {
    	dao = new UtenteDAOImpl();
    }
    return dao;
  } 
}
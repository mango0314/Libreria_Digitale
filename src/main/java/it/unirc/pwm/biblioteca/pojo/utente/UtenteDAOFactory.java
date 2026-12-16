package it.unirc.pwm.biblioteca.pojo.utente;


public class UtenteDAOFactory {

  private static UtenteDAO dao = null;
  
  private UtenteDAOFactory(){
  }
  
  public static synchronized UtenteDAO getDAO() { 
    if ( dao == null ) {
    	dao = new UtenteDAOImpl();
    }
    return dao;
  } 
}
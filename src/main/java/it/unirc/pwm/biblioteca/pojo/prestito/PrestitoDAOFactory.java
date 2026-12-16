package it.unirc.pwm.biblioteca.pojo.prestito;


public class PrestitoDAOFactory {

  private static PrestitoDAO dao = null;
  
  private PrestitoDAOFactory(){
  }
  
  public static synchronized PrestitoDAO getDAO() { 
    if ( dao == null ) {
    	dao = new PrestitoDAOImpl();
    }
    return dao;
  } 
}
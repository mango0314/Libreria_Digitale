package it.unirc.pwm.biblioteca.pojo.prestito;


public class PrestitoDAOFactory {

  private static PrestitoDAO dao = null;
  
  private PrestitoDAOFactory(){
  }
  
  public static synchronized PrestitoDAO getDAO() { // centralizzo qui la scelta dell'operazione e basterà cambiare solo questa
    if ( dao == null ) {
    	dao = new PrestitoDAOImpl();
    }
    return dao;
  } 
}
package it.unirc.pwm.biblioteca.pojo.lingua;


public class LinguaDAOFactory {

  private static LinguaDAO dao = null;
  
  private LinguaDAOFactory(){
  }
  
  public static synchronized LinguaDAO getDAO() { // centralizzo qui la scelta dell'operazione e basterà cambiare solo questa
    if ( dao == null ) {
    	dao = new LinguaDAOImpl();
    }
    return dao;
  } 
}
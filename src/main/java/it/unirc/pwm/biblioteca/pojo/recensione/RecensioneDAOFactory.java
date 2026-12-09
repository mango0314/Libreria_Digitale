package it.unirc.pwm.biblioteca.pojo.recensione;


public class RecensioneDAOFactory {

  private static RecensioneDAO dao = null;
  
  private RecensioneDAOFactory(){
  }
  
  public static synchronized RecensioneDAO getDAO() { // centralizzo qui la scelta dell'operazione e basterà cambiare solo questa
    if ( dao == null ) {
    	dao = new RecensioneDAOImpl();
    }
    return dao;
  } 
}
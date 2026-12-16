package it.unirc.pwm.biblioteca.pojo.recensione;


public class RecensioneDAOFactory {

  private static RecensioneDAO dao = null;
  
  private RecensioneDAOFactory(){
  }
  
  public static synchronized RecensioneDAO getDAO() { 
    if ( dao == null ) {
    	dao = new RecensioneDAOImpl();
    }
    return dao;
  } 
}
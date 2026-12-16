package it.unirc.pwm.biblioteca.pojo.lingua;


public class LinguaDAOFactory {

  private static LinguaDAO dao = null;
  
  private LinguaDAOFactory(){
  }
  
  public static synchronized LinguaDAO getDAO() { 
    if ( dao == null ) {
    	dao = new LinguaDAOImpl();
    }
    return dao;
  } 
}
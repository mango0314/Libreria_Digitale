package it.unirc.pwm.biblioteca.pojo.autore;


public class AutoreDAOFactory {

  private static AutoreDAO dao = null;
  
  private AutoreDAOFactory(){
  }
  
  public static synchronized AutoreDAO getDAO() { 
    if ( dao == null ) {
    	dao = new AutoreDAOImpl();
    }
    return dao;
  } 
}
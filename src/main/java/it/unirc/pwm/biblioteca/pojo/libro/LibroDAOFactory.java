package it.unirc.pwm.biblioteca.pojo.libro;


public class LibroDAOFactory {

  private static LibroDAO dao = null;
  
  private LibroDAOFactory(){
  }
  
  public static synchronized LibroDAO getDAO() {
    if ( dao == null ) {
    	dao = new LibroDAOImpl();
    }
    return dao;
  } 
}
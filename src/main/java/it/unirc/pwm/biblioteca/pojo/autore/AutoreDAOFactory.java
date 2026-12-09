package it.unirc.pwm.biblioteca.pojo.autore;


public class AutoreDAOFactory {

  private static AutoreDAO dao = null;
  
  private AutoreDAOFactory(){
  }
  
  public static synchronized AutoreDAO getDAO() { // centralizzo qui la scelta dell'operazione e basterà cambiare solo questa
    if ( dao == null ) {
    	dao = new AutoreDAOImpl();
    }
    return dao;
  } 
}
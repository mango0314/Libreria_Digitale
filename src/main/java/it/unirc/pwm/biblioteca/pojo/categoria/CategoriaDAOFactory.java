package it.unirc.pwm.biblioteca.pojo.categoria;


public class CategoriaDAOFactory {

  private static CategoriaDAO dao = null;
  
  private CategoriaDAOFactory(){
  }
  
  public static synchronized CategoriaDAO getDAO() { // centralizzo qui la scelta dell'operazione e basterà cambiare solo questa
    if ( dao == null ) {
    	dao = new CategoriaDAOImpl();
    }
    return dao;
  } 
}
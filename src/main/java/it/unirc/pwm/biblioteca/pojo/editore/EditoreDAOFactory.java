package it.unirc.pwm.biblioteca.pojo.editore;


public class EditoreDAOFactory {

  private static EditoreDAO dao = null;
  
  private EditoreDAOFactory(){
  }
  
  public static synchronized EditoreDAO getDAO() { // centralizzo qui la scelta dell'operazione e basterà cambiare solo questa
    if ( dao == null ) {
    	dao = new EditoreDAOImpl();
    }
    return dao;
  } 
}
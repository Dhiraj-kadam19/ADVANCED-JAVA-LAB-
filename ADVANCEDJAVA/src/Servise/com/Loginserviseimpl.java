package Servise.com;

public class Loginserviseimpl implements loginservise {
         private loginservise dao;
         
         
         public Loginserviseimpl() {
     		super();
     		this.dao = new Loginserviseimpl();
     	}
         
	@Override
	public String validateUser(String uname, String passwd) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void closeMyConnection() {
		// TODO Auto-generated method stub
		dao.closeMyConnection();	
	}

}
 
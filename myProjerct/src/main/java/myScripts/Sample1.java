package myScripts;

import java.util.ResourceBundle;

public class Sample1 {
	
	
	public int login(String uName,String pw)
	{
		
		ResourceBundle rb = ResourceBundle.getBundle("config");
		String un = rb.getString("userName");
		String pwd = rb.getString("pwd");
		if(un.equals(uName) && pw.equals(pwd))
			return 1;
		else
			return -1;
		
	}

}

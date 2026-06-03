 package com.demo.service;

import com.demo.dao.logindao;
import com.demo.dao.logindaoimpl;

public class loginserviceimpl implements loginservice {


	private logindao ldao;
	
	public loginserviceimpl() {
		
		this.ldao=new logindaoimpl();
	}
    
	
}

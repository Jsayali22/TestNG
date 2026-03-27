package com.crm.pom;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class Demo {
	
	     @Test
	     
	    public void test( ) throws IOException {
	    	  
	    	 
	    	 Properties p = new Properties();
	    	 FileInputStream file = new FileInputStream("./src/main/java/com/crm/pom/OrangeHRM.properties");
	    	 p.load(file);
	    	  String browser = p.getProperty("brower");
	    	  System.out.println(browser);
	    	 
	    	
	    	
	    }

}

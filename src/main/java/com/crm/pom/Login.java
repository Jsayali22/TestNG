package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v120.page.Page;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {
	
	
	@FindBy(name = "username")
    private  WebElement username;  
	
	
	@FindBy(css="inpute[type='password']")
	private WebElement password;  
	
	@FindBy(xpath ="//button[@type='submit']")
	private WebElement login_button;
	
	public Login(WebDriver driver)  {
		
		PageFactory.initElements(driver,this);
		
	}
	

	public WebElement getUsername1() {
		
		return username;
		
	}
	
   public WebElement getPassword1() {
		
		return password;
		
	}
   
   public WebElement getLogin_button1() {
		
		return login_button ;
		
	}


   public WebElement getUsername() {
	return username;
   }


   public void setUsername(WebElement username) {
	this.username = username;
   }


   public WebElement getPassword() {
	return password;
   }


   public void setPasseord(WebElement passeord) {
	this.password = passeord;
   }


   public WebElement getLogin_button() {
	return login_button;
   }


   public void setLogin_button(WebElement login_button) {
	this.login_button = login_button;
   }

   
   
}

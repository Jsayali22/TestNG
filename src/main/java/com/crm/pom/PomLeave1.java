package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PomLeave1 {
	
	
	
public static WebDriver driver;
	
	@FindBy(xpath = "//span[text()='Leave']")
	private WebElement leave;
	
	public PomLeave1() {
        PageFactory.initElements(driver, this);
	}
	
	public WebElement leaveModule()
	{
		return leave;
	}


}

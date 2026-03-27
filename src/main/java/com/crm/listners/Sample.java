package com.crm.listners;

import java.io.File;
import java.time.LocalDateTime;
import java.time.chrono.ChronoLocalDateTime;
import java.util.logging.FileHandler;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import utility.BaseClass;

public class     Sample  extends BaseClass implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
		
		System.out.println("onTestStart");
					}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("onTestSuccess");
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		
		
		
		
		System.out.println("onTestFailure");
		
		try {
			
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
			// TODO: handle exception
		}
		
		TakesScreenshot ts = (TakesScreenshot) driver;  
		String date  = LocalDateTime.now().toString().replace(";", "-");
		String dyDate = "TestCase" + date;
		File from = ts.getScreenshotAs(OutputType.FILE);
		File to = new File(".\\src\\test\\resources\\screenshots\\"  + dyDate + ".png");
		try {
			
			org.openqa.selenium.io.FileHandler.copy(from,to);
			
		} catch (Exception e) {
			e.printStackTrace();
			// TODO: handle exception
		}
		
		
		
		
			}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("onTestSkipped");
			}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("onStart");
			}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("onFinish");
			}
	
	
	
	

}

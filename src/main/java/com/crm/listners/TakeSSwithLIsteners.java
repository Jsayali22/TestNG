package com.crm.listners;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.BaseClass;

public class TakeSSwithLIsteners  extends BaseClass{
	
	@Test(priority = 0)
	
	

	public void main1() {
		System.out.println("I am main1 ");
				
		
	}
	
	@Test (priority = 1)
	public void main2() {
		System.out.println("I am main2 ");
	}
	
	@Test(priority = 2 , dependsOnMethods ="main2")
	public void main3() {
		System.out.println("I am main3");
	
	
	

	
	}
}
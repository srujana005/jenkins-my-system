package com.ExpandTesting.tests;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ExpandTesting.Pages.LoginPage;
import com.ExpandTesting.base.Setup;
import com.ExpandTesting.dataproviders.Logindata;


public class LoginTest extends Setup {

	LoginPage lp;

	@BeforeMethod
	public void setup1() {
		initialization();
		lp = new LoginPage(driver);

	}

	@Test(priority = 1)
	public void loginwithValidCred() throws InterruptedException {

		Thread.sleep(5000);
		lp.clickLogin();
		lp.enterUsername("practice");
		lp.enterPassword("SuperSecretPassword!");
		Thread.sleep(5000);
		lp.clickLoginbtn();
		String act = lp.getLoginText();
		assertEquals(act, "You logged into a secure area!");
	}

	@Test(priority = 2)
	public void loginwithInValidCred() throws InterruptedException {

		Thread.sleep(3000);
		lp.clickLogin();
		lp.enterUsername("praicex");
		lp.enterPassword("SupercretPassword!");
		Thread.sleep(5000);
		lp.clickLoginbtn();
		String act = lp.getLoginText();
		assertEquals(act, "You logged into a secure area!");
		System.out.println("hi");
	}
	@Test(priority = 3,dataProvider ="logindata" ,dataProviderClass=Logindata.class )
	public void login(String username,String password) throws InterruptedException {

		Thread.sleep(5000);
		lp.clickLogin();
		lp.enterUsername(username);
		lp.enterPassword(password);
		Thread.sleep(5000);
		lp.clickLoginbtn();
		String act = lp.getLoginText();
		assertEquals(act, "You logged into a secure area!");
	}

}

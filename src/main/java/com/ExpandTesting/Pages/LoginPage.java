package com.ExpandTesting.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ExpandTesting.base.Setup;
import com.ExpandTesting.utils.Elent;

public class LoginPage extends Setup{
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath="//a[text()='Test Login Page']")
	 private WebElement clickOnLogin;
	
	public void clickLogin()
	{
		Elent.click(clickOnLogin);
	}
	
	
	//By username=By.xpath("")
	//driver.findElement(useranme).sendkeys("");
	
	
	@FindBy(id="username")
	private WebElement usrname;
	public void enterUsername(String s)
	{
		Elent.sendKeys(usrname, s);
	}
	
	@FindBy(id="password")
	private WebElement password;
	public void enterPassword(String s)
	{
		Elent.sendKeys(password, s);
	}
	
	@FindBy(xpath="//button[text()='Login']")
	private WebElement loginbtn;
	public void clickLoginbtn()
	{
		Elent.click(loginbtn);
	}
	@FindBy(xpath="//b[text()='You logged into a secure area!']")
	private WebElement logintext;
	
	public String getLoginText()
	{
		return logintext.getText();
	}
	

}

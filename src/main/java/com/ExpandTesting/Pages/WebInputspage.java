package com.ExpandTesting.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ExpandTesting.utils.Elent;

public class WebInputspage {
	
	
	//1.webelements
	//2.methods
	//3.constructors
	
	
//Note 1:  dont write the assertion in pages
	//2.dont hard code any value
	public WebInputspage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//a[text()='Web inputs']")
	 private WebElement WebInputlink;
	
	public void clickntn()
	{
		Elent.click(WebInputlink);
	}
	
	@FindBy(xpath="//h1[text()='Web inputs page for Automation Testing Practice']")
	private WebElement WeBInputText;
	
	public String verifyDisplyWebInputText()
	{
		
		String webtext=WeBInputText.getText();
		
		return webtext;
	}
	
	//String text=driver.findElmnet(By.cx("")).getText();
	
	

}

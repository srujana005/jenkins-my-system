package com.ExpandTesting.utils;

import org.openqa.selenium.WebElement;

public class Elent {
	
	
	public static void click(WebElement ele)
	{
		ele.click();
	}
	public static void sendKeys(WebElement ele,String data)
	{
		ele.sendKeys(data);
	}
	

}

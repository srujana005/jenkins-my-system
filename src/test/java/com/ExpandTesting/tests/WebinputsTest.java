package com.ExpandTesting.tests;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ExpandTesting.Enum.Titles;
import com.ExpandTesting.Pages.WebInputspage;
import com.ExpandTesting.base.Setup;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

public class WebinputsTest extends Setup {

	WebInputspage wp;

@BeforeMethod
	public void setup() {
		initialization();
		wp= new WebInputspage(driver);
		

	}

	@Feature("Webinput")
	@Description("validating the webinput text")
	@Story("strory 1")
	@Severity(SeverityLevel.MINOR)

	@Test

	public void verifyDisplayText() throws InterruptedException

	{
		
		Thread.sleep(5000);
		wp.clickntn();
		String act = wp.verifyDisplyWebInputText();
		System.out.println(act);
		//String exp = "Web inputs page for Automation Testing Practice";
		assertEquals(act, Titles.webInputTitle);
		System.out.println("text will be avaailable");

	}

}

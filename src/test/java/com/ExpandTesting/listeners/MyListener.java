package com.ExpandTesting.listeners;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.ExpandTesting.base.Setup;

import io.qameta.allure.Attachment;

public class MyListener extends Setup implements ITestListener{

	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		try {
		
			takescreenshot();
			takeScree();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.out.println("screenshot not taken");
		}
		
	}
	
	public void takescreenshot() throws IOException
	{
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File des=new File("./fail.png");
		FileUtils.copyFile(src, des);
		
		
	}
	
	@Attachment(value="Failure Screenshot ",type="image/png")
	
   public byte[] takeScree()
   {
	   
	   TakesScreenshot ts=(TakesScreenshot)driver;
	   byte[] src=ts.getScreenshotAs(OutputType.BYTES);
	return src;
	   
   }

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		System.out.println("test is started");
	}

}

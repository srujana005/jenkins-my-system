package com.ExpandTesting.base;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.ExpandTesting.Enum.TimeUnits;

public class Setup {
	
	public static WebDriver driver;
	static File f;
	static Properties prop;
	static FileInputStream fis;
	static String browsername;
	static String url;
	
	public Setup()
	{
		f=new File("./Config/config.properties");
		prop=new Properties();
		try {
			fis=new FileInputStream(f);
			prop.load(fis);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			
			System.out.println("confif file is missing");
			e.printStackTrace();
		}
	 catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("property file not loaded");
			e.printStackTrace();
		}
		
		
	}
	
	public static void initialization()
		
	{
		Setup s=new Setup();
		browsername=prop.getProperty("browser");
		System.out.println(browsername);
		
	
		
		if(browsername.equalsIgnoreCase("chrome"))
		{
			driver=new ChromeDriver();
		}
		else if(browsername.equalsIgnoreCase("edge"))
		{
			driver=new EdgeDriver();
		}
		else if(browsername.equalsIgnoreCase("firefox"))
		{
			driver=new FirefoxDriver();
		}
		
		else
		{
			System.out.println("no browser found");
			return;
		}
		
		url=prop.getProperty("url");
		System.out.println(url);
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(TimeUnits.IMP_WAIT));
		driver.manage().deleteAllCookies();
	
		
		
	}
	
	

}

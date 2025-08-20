package com.ExpandTesting.dataproviders;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;

public class Logindata {
	
	File  f;
	
	FileInputStream fis;
	Workbook wb;
	
	
	
	@DataProvider
	
	public  String[][] logindata()
	{
		
		
		String s[] [];
		
	f=new File("./ExcelData/data.xlsx");//path of the file
	try {
		fis=new FileInputStream(f);
	 wb=WorkbookFactory.create(fis);//read the data from the file
	} catch (FileNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
		System.out.println("file not found");
	}
		
	 catch (EncryptedDocumentException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
		System.out.println("excel file not opened");
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
		System.out.println("file not opened");
	} 
		
		Sheet s1=wb.getSheetAt(0);
		int Rows=s1.getLastRowNum();
		int Cols=s1.getRow(0).getLastCellNum();
		
		s=new String[Rows][Cols];
		System.out.println("Rows-------------->"+Rows);
		System.out.println("columns------------------>"+Cols);
		
		for(int i=0;i<Rows;i++)
		{
			Row row=s1.getRow(i);
			
			for(int j=0;j<Cols;j++)
			{
				Cell c=row.getCell(j);
				
				s[i][j]=c.toString();
			}
		}
		
		
		return s;
		
	}
	
	
	

}

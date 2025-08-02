package com.excel6;


import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import sun.awt.SunHints.Value;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.NumberToTextConverter;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public class DataDriven {

	public ArrayList<String> getdata(String testcasename) throws IOException {
		
		
		
		
		FileInputStream fis = new FileInputStream("E:/RestAssured/testdoc.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(fis);

		//System.out.print("HI sheet1");
		int sheets=workbook.getNumberOfSheets();
		//System.out.print(sheets);
		boolean sheetFound = false;
		ArrayList<String> li=new ArrayList<String>();
		for(int i=0;i<sheets;i++)
		{
			
			if(workbook.getSheetName(i).equalsIgnoreCase("testsheet"))
			{
			//	System.out.print("HI sheet");
				sheetFound=true;
				XSSFSheet sheet=workbook.getSheetAt(i); //sheet is collection of rows
				//System.out.println("hi this is inside "+sheet);
				Iterator<Row> row=sheet.iterator(); //row is collection of cells
				
				Row firstrow=row.next();
				Iterator<Cell> ce=firstrow.cellIterator();
				int k=0,column=0;
				while(ce.hasNext())
				{
					Cell value=ce.next();
					if(value.getStringCellValue().equalsIgnoreCase("TestCase"))
					{
						column=k;
					}
					k++;
				}
				System.out.println(column);
			
				while(row.hasNext())
				{
					Row r=row.next();
					if(r.getCell(column).getStringCellValue().equalsIgnoreCase("Add User"))
					{
						//System.out.print("HI i am in add user?"+row);
						Iterator<Cell> ce_add_user=r.cellIterator();
						while(ce_add_user.hasNext())
						{
							Cell c=ce_add_user.next();
							if(c.getCellType()==CellType.STRING)
							{
								li.add(c.getStringCellValue());
							}
							else
							{
								
								li.add(NumberToTextConverter.toText(c.getNumericCellValue()));
							}
						
						}
					}
				}
			}
			
		}
		return li;
		
		//indentify  the column and row
		
		
		//grab this login data and feed our test
		
	

	}

}

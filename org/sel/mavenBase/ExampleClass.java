package org.sel.mavenBase;

import java.io.IOException;

public class ExampleClass extends BaseClass {

	public static void main(String[] args) throws IOException {
		
		driverLaunch();
		obtainUrl("https://www.facebook.com/");
		
		FacebookLogin page = new FacebookLogin();
		
		/*sendKeys(page.getUser(), "devi");
		sendKeys(page.getPassword(),"12345");
		click(page.getButton());*/
		
		sendKeys(page.getUser(),getExcelData("StudentsData","dataSheet", 1, 1));
		sendKeys(page.getPassword(),getExcelData("StudentsData","dataSheet",1,2));
		
		//get all cell count
		System.out.println(getTotalRowsAndCellCount("StudentsData","dataSheet"));
		
		//print all the date from excel file
		
		System.out.println(getAllCellsValuea("StudentsData","dataSheet",1));
		
		
		
	}
}
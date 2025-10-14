package org.sel.mavenBase;

import java.awt.AWTException;


import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Set;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.*;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

/* This is base class for all the reoccuring concepts aligned in single
class to maintain code reusabilit*/
public class BaseClass {
	
	public static WebDriver driver ;
	
	public static WebDriver driverLaunch(){
		WebDriverManager.chromedriver().setup();
		return driver = new ChromeDriver();
	}

	public static String obtainUrl(String url) {
		driver.get(url);
		return url;
	}

	public static String getTitle(){
		String title = driver.getTitle();
		return title;	
	}
	
	public static String currentUrl(String currentUrl) {
		driver.getCurrentUrl();
		return currentUrl;	
	}
	
	public static void enterSendKeys(WebElement element, String value) {
		element.sendKeys(value,Keys.ENTER);
	}

	public static void sendKeys(WebElement element, String value) {
		element.sendKeys(value);
	}
	
	public static void click(WebElement element) {
		element.click();
	}
	
	public static String getAttribute(WebElement element, String attribute) {
		element.getAttribute(attribute);
		return attribute;
	}
	
	public static void moveToElements(WebElement element) {
		Actions action = new Actions(driver);
		action.moveToElement(element).perform();	
	}
	
	public static void actionClick(WebElement element) {
		Actions action = new Actions(driver);
		action.click(element).perform();
	}
	
	public static void actionClickAndHold(WebElement element) {
		Actions action = new Actions(driver);
		action.clickAndHold(element).perform();
	}
	
	public static void actionContextClick(WebElement element) {
		Actions action = new Actions(driver);
		action.contextClick(element).perform();
	}
	
	public static void actionDragAndDrop(WebElement source, WebElement target) {
		Actions action = new Actions(driver);
		action.dragAndDrop(source, target).perform();
	}
	
	public static void actionDoubleClick(WebElement element) {
		Actions action = new Actions(driver);
		action.doubleClick(element).perform();
	}
	
	public static void actionRelease(WebElement element) {
		Actions action = new Actions(driver);
		action.release(element).perform();
	}
	
	public static String getText(WebElement element) {
		String text = element.getText();
		return text;
	}
	
	public static String tagName(WebElement element) {
		String tagName = element.getTagName();
		return tagName;
	}
	
	public static Boolean displayed(WebElement element) {
		Boolean display = element.isDisplayed();
		return display;		
	}
	
	public static Boolean enabled(WebElement element) {
		Boolean enable = element.isEnabled();
		return enable;		
	}
	
	public static Boolean selected(WebElement element) {
		Boolean select = element.isSelected();
		return select;		
	}
	
	public static String toStringConversion(WebElement element) {
		String string = element.toString();
		return string;
	}
	
	public static void selectByIndex(WebElement element, int index){
		Select select = new Select(element);
		select.selectByIndex(index);
	}
	
	public static void selectByValue(WebElement element, String value){
		Select select = new Select(element);
		select.selectByValue(value);
	}
	
	public static void selectByVisibleText(WebElement element, String text){
		Select select = new Select(element);
		select.selectByVisibleText(text);
	}
	
	public static List<WebElement> selectAllOptions(WebElement element, String options) {
		Select select = new Select(element);
		List<WebElement> allSelectedOptions = select.getAllSelectedOptions();
		return allSelectedOptions;
	}
	
	public static void deselectByIndex(WebElement element, int index){
		Select select = new Select(element);
		select.deselectByIndex(index);
	}
	
	public static void deselectByValue(WebElement element, String value){
		Select select = new Select(element);
		select.deselectByValue(value);
	}
	
	public static void deselectByVisibleText(WebElement element, String text){
		Select select = new Select(element);
		select.deselectByVisibleText(text);
	}
	
	public static void deselectAllOptions(WebElement element) {
		Select select = new Select(element);
		select.deselectAll();
	}
	
	public static WebElement getFirstSelectedOption(WebElement element){
		Select select = new Select(element);
		WebElement firstSelectedOption = select.getFirstSelectedOption();
		return firstSelectedOption;
	}
	
	public static void tabPress(WebElement element) throws AWTException {
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_TAB);
	}
	
	public static void tabRelease(WebElement element) throws AWTException {
		Robot robot = new Robot();
		robot.keyRelease(KeyEvent.VK_TAB);
	}
	
	public static void enterPress(WebElement element) throws AWTException {
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_ENTER);
	}
	
	public static void enterRelease(WebElement element) throws AWTException {
		Robot robot = new Robot();
		robot.keyRelease(KeyEvent.VK_ENTER);
	}
	
	public static void frameSwitch(WebElement element) {
		driver.switchTo().frame(element);
	}
	
	public static void parentFrameSwitch(WebElement element) {
		driver.switchTo().parentFrame();
	}
	
	public static void windowHandle() {
		String parentId = driver.getWindowHandle();
		Set<String> allId = driver.getWindowHandles();
		
		for(String eachId : allId) {
			if(!eachId.equals(parentId)) {
				driver.switchTo().window(eachId);
			}
		}
	}
	
	public static void quit() {
		driver.quit();
	}
	
	public static void executeScrollIntoView(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeAsyncScript("arguments[0].scrollIntoView(true)", element);		
	}
	
	public static void executeSetAttribute(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeAsyncScript("arguments[0].setAttribute", element);	
	}
	
	public static String getExcelData(String fileName, String sheetName, int rows, int cells) throws IOException {
		File file = new File("C:\\Users\\DEVIDURGA\\eclipse-workspace\\Maven_Sample\\src\\test\\resources\\"+fileName+".xlsx");
		FileInputStream input = new FileInputStream(file);
		
		Workbook book = new XSSFWorkbook(input);
		Sheet sheet = book.getSheet(sheetName);
		
		Row row = sheet.getRow(rows);
		Cell cell = row.getCell(cells);
		
		int cellType = cell.getCellType();
		String value = null;
		
		if(cellType == 1) {
			value = cell.getStringCellValue();
		}
		else {
			if(DateUtil.isCellDateFormatted(cell)) {
				Date dateCellValue = cell.getDateCellValue();
				SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy");
				value = dateFormat.format(dateCellValue);
			}
			else {
				double number = cell.getNumericCellValue();
				long longNumber = (long)number;
				value = String.valueOf(longNumber);
			}
		}
		
		return value;
	}
	
	public static int getTotalRowsAndCellCount(String fileName, String sheetName) throws IOException {
		
		File file = new File("C:\\Users\\DEVIDURGA\\eclipse-workspace\\Maven_Sample\\src\\test\\resources\\"+fileName+".xlsx");
		FileInputStream input = new FileInputStream(file);
		
		Workbook book = new XSSFWorkbook(input);
		Sheet sheet = book.getSheet(sheetName);
	        int rowCount = sheet.getLastRowNum() + 1;
	        
	        int totalCells = 0;
	        for (int i = 0; i < rowCount; i++) {
	            Row row = sheet.getRow(i);
	            if (row != null) { 
	                totalCells += row.getLastCellNum(); 
	            }
	        }
			return totalCells;
	    }
	
	public static Cell getAllCellsValuea(String fileName, String sheetName, int rows) throws IOException {
		

		File file = new File("C:\\Users\\DEVIDURGA\\eclipse-workspace\\Maven_Sample\\src\\test\\resources\\"+fileName+".xlsx");
		FileInputStream input = new FileInputStream(file);
		
		Workbook book = new XSSFWorkbook(input);
		Sheet sheet = book.getSheet(sheetName);
		
		Row row = sheet.getRow(rows);
		int rowCount = sheet.getPhysicalNumberOfRows();
		int cellCount = row.getPhysicalNumberOfCells();
		Cell cell = null;
		
		for(int i=0; i<rowCount; i++) {
			Row rowLoopCount = sheet.getRow(i);
			for(int j=0; j<cellCount; j++) {
			 cell = rowLoopCount.getCell(j);
			}
		}
		
		return cell;
	}
	}
	

	
	


package org.sel.mavenBase;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.*;

public class FlipkartHome extends BaseClass{

	public FlipkartHome() {
		PageFactory.initElements(driver, this);
	}
	
	@FindAll({@FindBy (xpath = "//input[@type='text']"), @FindBy (xpath = "//input[@name='q']")})
	private WebElement search;

	public WebElement getSearch() {
		return search;
	} 
	
	@FindBy(xpath = "(//div[@class='KzDlHZ'])[1]")
	private WebElement phone;

	public WebElement getPhone() {
		return phone;
	}
		
	@FindBy(xpath = "//button[@class='QqFHMw vslbG+ In9uk2']")
	private WebElement addToCart;

	public WebElement getAddToCart() {
		return addToCart;
	}
	
	
	
	
	
}

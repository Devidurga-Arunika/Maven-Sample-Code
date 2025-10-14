package org.sel.mavenBase;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FacebookLogin extends BaseClass{

	public FacebookLogin() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy (id = "email")
	private WebElement user;
	
	@FindBy (id = "pass")
	private WebElement password;
	
	@FindBy (name = "login")
	private WebElement button;

	public WebElement getUser() {
		return user;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getButton() {
		return button;
	}
	
	
	
}

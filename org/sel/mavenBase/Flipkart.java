package org.sel.mavenBase;

public class Flipkart extends BaseClass {
	
	public static void main(String[] args) throws InterruptedException {
		driverLaunch();
		obtainUrl("https://www.flipkart.com/");
		
		FlipkartHome home = new FlipkartHome();
		enterSendKeys(home.getSearch(),"Iphone");
		
		click(home.getPhone());
		Thread.sleep(3000);
		
		windowHandle();
		System.out.println(getTitle());
		click(home.getAddToCart());
		
		
		
		
		
		
		
		
		
	}


}

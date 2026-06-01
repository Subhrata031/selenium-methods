package Locator1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearn_CSSSelector {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		//create object for chromedriver class
		WebDriver driver=new ChromeDriver();
		
		//maximize the browser
		driver.manage().window().maximize();
		
		//navigate to url
		driver.get("https://demowebshop.tricentis.com/");
		
	//identify search text field using id
		driver.findElement(By.id("small-searchterms")).sendKeys("computer");
		
		//hard wait
		Thread.sleep(2000);
		
		//identify search button using css selector
		//driver.findElement(By.cssSelector("[type='submit']")).click();
		
		driver.findElement(By.cssSelector("['button-1 search-box-button']")).click();

	}

}

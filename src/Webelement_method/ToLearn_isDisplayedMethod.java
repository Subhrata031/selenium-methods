package Webelement_method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearn_isDisplayedMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//create object for chrome driver
		WebDriver driver=new ChromeDriver();
				
		//maximize the browser
		driver.manage().window().maximize();
				
		//navigate the url
		driver.get("https://demowebshop.tricentis.com/login");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		Thread.sleep(2000);
		WebElement element = driver.findElement(By.xpath("//span[contains"
				+ "(text(),'n was unsuccessful. Pleas')]"));
		Thread.sleep(1000);
		boolean displayed = element.isDisplayed();
		Thread.sleep(1000);
		System.out.println(displayed); 
		
		
		
				

	}

}

package Locator1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathMultipleAttribute {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//create object for chrome driver
		WebDriver driver=new ChromeDriver();
		//maximize the browser
		driver.manage().window().maximize();
		//navigate the url
		driver.get("https://demowebshop.tricentis.com/login");
		//hard wait
		Thread.sleep(1000);
		//identify email text field using xpath axcs
		driver.findElement(By.xpath("//label[@for='Email']/following-sibling::input")).sendKeys("subhrata@chgmail.com");
		//identify the forgot password using xpath axc
		driver.findElement(By.xpath("//label[@for='RememberMe']/following-sibling::span/child::a")).click();
	}

}

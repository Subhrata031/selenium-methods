package Webelement_method;

import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class To_learnGetRectMethod {
	
	public static void main(String[] args) throws InterruptedException {
		
		//create object for chrome driver
		WebDriver driver=new ChromeDriver();
				
		//maximize the browser
		driver.manage().window().maximize();
				
		//navigate to url
		driver.get("https://demowebshop.tricentis.com/");
		
		//identify the web element and store that in local variable
		WebElement element = driver.findElement(By.xpath("//img[@alt='Tricentis Demo Web Shop']"));
		
		//call getRect()
		Rectangle rect = element.getRect();
		System.out.println(rect);
		System.out.println(rect.getHeight());
		System.out.println(rect.getWidth());
		System.out.println(rect.getX());
		System.out.println(rect.getY());
				
}
}
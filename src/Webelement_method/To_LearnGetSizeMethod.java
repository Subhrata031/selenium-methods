package Webelement_method;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class To_LearnGetSizeMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//create object for chrome driver
		WebDriver driver=new ChromeDriver();
		
		//maximize the browser
		driver.manage().window().maximize();
		
		//navigate to url
		driver.get("https://demowebshop.tricentis.com/");
		
		//identify the web element and store that in local variable
		WebElement element = driver.findElement(By.xpath("//img[@alt='Tricentis Demo Web Shop']"));
		
		//call getSize()
		Dimension size = element.getSize();
		System.out.println(size);
		System.out.println(size.getHeight());
		System.out.println(size.getWidth());
		
		//call getLocation()
		 Point location = element.getLocation();
		 
		 System.out.println(location);
		 System.out.println(location.getX());
		 System.out.println(location.getY());
		

	}

}

package Webelement_method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearn_isSelectedMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//create object for chrome driver
		WebDriver driver=new ChromeDriver();
		
		//maximize the browser
		driver.manage().window().maximize();
		
		//navigate the url
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		WebElement element = driver.findElement(By.xpath("//input[@id='pollanswers-1']"));
		Thread.sleep(3000);
		boolean selected = element.isSelected();
		System.out.println(selected);
		Thread.sleep(3000);
		element.click();
		Thread.sleep(3000);
		selected = element.isSelected();
		System.out.println(selected);
	
		
	}

}

package Webelement_method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearn_getattribute_usingFlipkart {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//create object for chrome driver
		WebDriver driver=new ChromeDriver();
		//maximize the web page
		driver.manage().window().maximize();
		//navigate to url
		driver.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		//identity web element and capture the text
		String attributevalue = driver.findElement(By.xpath("//input[@title='Search for Products, Brands and More']"))
				.getAttribute("type");
		System.out.println(attributevalue);
						
	}

}

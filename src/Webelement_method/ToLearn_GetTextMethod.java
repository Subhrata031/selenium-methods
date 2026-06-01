package Webelement_method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearn_GetTextMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//create object for chrome driver
		WebDriver driver=new ChromeDriver();
		//maximize the web page
		driver.manage().window().maximize();
		//navigate to url
		driver.get("https://demowebshop.tricentis.com/");
		//identity web element and capture the text
		String text = driver.findElement(By.xpath("//a[@class='ico-register']")).getText();
		System.out.println(text);
		

	}

}

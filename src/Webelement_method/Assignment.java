package Webelement_method;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.olacabs.com/");
		Thread.sleep(3000);
		WebElement Current_location_field = driver.findElement(By.id("textbox1"));
		String tagnametext = Current_location_field.getTagName();
		System.out.println(tagnametext);
		String AttributeValue = driver.findElement(By.xpath("//input[@placeholder='Current Location']")).getAttribute("class");
		System.out.println(AttributeValue);
		 WebElement element = driver.findElement(By.xpath("//input[@placeholder='Current Location']"));
		 //call cssvalue()
		 String cssvalue = element.getCssValue("color");
		 System.out.println(cssvalue);
		
		}

}

package Webelement_method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearn_isEnabledMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		Thread.sleep(1000);
		
		driver.get("https://www.redbus.in/");
		Thread.sleep(10000);
		WebElement element = driver.findElement(By.xpath("//button[text()='Today']"));
		boolean status = element.isEnabled();
		System.out.println(status);
		Thread.sleep(10000);
		status = element.isEnabled();
		System.out.println(status);
		
		

	}

}

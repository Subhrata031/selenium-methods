package Webelement_method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearn_ClearMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@name='field-keywords']")).sendKeys("Mobiles");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@name='field-keywords']")).clear();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@name='field-keywords']")).sendKeys("dress");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@type='submit']")).submit();
	}

}

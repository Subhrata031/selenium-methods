package Locator1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_axcs {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.primegoldgroup.com/");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//div[@class='modal-body']/child::button")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[contains(text(),'DEALERSHIP')]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[@href='#benefits' and text()= 'Benefits & Advantages']")).click();
	}

}

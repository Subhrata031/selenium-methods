package Locator1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathAssignment2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://biriyanizone.com/");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[@href='https://order.biriyanizone.com/']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[contains(@aria-label,'Close')][1]")).click();
	}

}

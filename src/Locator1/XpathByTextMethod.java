package Locator1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByTextMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		//create object for chrome driver class
		WebDriver driver=new ChromeDriver();
		//maximize the browser
		driver.manage().window().maximize();
		//navigate to an url
		driver.get("https://demowebshop.tricentis.com/");
		//hard wait
		Thread.sleep(1000);
		//identify the web element by using text()
		driver.findElement(By.xpath("//a[text()='Facebook']")).click();
		

	}

}

 package Locator1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_usingNormalize_space {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		
		String disclamier = driver.findElement(By.xpath("//div[normalize-space(@class)='footer-disclaimer']")).getText();
		System.out.println(disclamier);

	}

}

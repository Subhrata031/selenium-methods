package Locator;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;

public class CopyPasteWithoutShortcut {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
		WebElement username=driver.findElement(By.id("email"));
		username.sendKeys("abhijit");
		WebElement password=driver.findElement(By.id("pass"));
		password.sendKeys(username.getAttribute("value"));
		if(password.getAttribute("value").equals("abhijit"))
			System.out.println("validated");

	}

}

package Locator;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Clear {

	public static void main(String[] args)throws InterruptedException{
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
		WebElement username=driver.findElement(By.id("email"));
		username.sendKeys("selenium");
		Thread.sleep(5000);
		username.clear();	
		
		driver.findElement(By.id("email")).sendKeys("java");
		Thread.sleep(5000);
		driver.findElement(By.id("email")).clear();

	}

}

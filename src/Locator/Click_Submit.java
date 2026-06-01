package Locator;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;

public class Click_Submit {

	public static void main(String[] args) throws InterruptedException{
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
		WebElement loginButton=driver.findElement(By.name("login"));
		Thread.sleep(3000);
		loginButton.click();
		WebElement username=driver.findElement(By.id("email"));
		Thread.sleep(3000);
		username.sendKeys("Subhrata");
		username.submit();
		
	}

}

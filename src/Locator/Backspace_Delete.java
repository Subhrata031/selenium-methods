package Locator;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class Backspace_Delete {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
		WebElement username=driver.findElement(By.id("email"));
		username.sendKeys("selenium");
		username.sendKeys(Keys.CONTROL,"a");
		username.sendKeys(Keys.BACK_SPACE);
		//username.sendKeys(Keys.DELETE);	

	}

}

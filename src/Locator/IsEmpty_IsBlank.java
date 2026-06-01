package Locator;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;

public class IsEmpty_IsBlank {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
		WebElement username=driver.findElement(By.id("email"));
		//username.sendKeys("selenium");
		username.sendKeys(" ");
		System.out.println(username.getAttribute("value").isEmpty());
		System.out.println(username.getAttribute("value").isBlank());
		


	}

}

package Locator;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;

public class TextClearedOrNot {

	public static void main(String[] args) throws InterruptedException{
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
		WebElement username=driver.findElement(By.id("email"));
		username.sendKeys("selenium");
		System.out.println(username.getAttribute("value"));
		Thread.sleep(3000);
		username.clear();
		if(username.getAttribute("value").length()==0)
			System.out.println("text is cleared");
	}

}

package Locator;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class DeletedOneByOne {

	public static void main(String[] args) throws InterruptedException{
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
		WebElement username=driver.findElement(By.id("email"));
		username.sendKeys("nandini");
		int length=username.getAttribute("value").length();
		
		for(int i=0;i<length;i++)
		{
			Thread.sleep(2000);
			username.sendKeys(Keys.BACK_SPACE);
		}
	}

}

package Locator;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;



public class XpathByContains {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
		driver.findElement(By.xpath("//input[contains(@placeholder,'Email address')]")).sendKeys("Ram");
		driver.findElement(By.xpath("//a[contains(text(),'Forgotten')]")).click();

		

	}

}

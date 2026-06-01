package Assignment;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

import org.openqa.selenium.By;


public class Q42 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.yahoo.com/");
		driver.findElement(By.id("ybar-sbq")).sendKeys("selenium");
		Thread.sleep(5000);
		List<WebElement> allsuggestions =driver.findElements(By.xpath("//b[text()='selenium']/.."));
		for(WebElement ele: allsuggestions)
		{
			if(ele.getText().equals("selenium download"))
			{
				ele.click();
				
				break;
			}
		}
	}

}

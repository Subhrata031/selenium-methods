package Synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ToLearn_ImplicitWait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//create object for ChromeDriver class
		WebDriver driver=new ChromeDriver();
		
		//implicit wait command
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));//second line of code
		
		//maximize the browser
		driver.manage().window().maximize();//3rd line of code
		
		//navigate to url
		driver.get("https://www.redbus.in/");
		
		//identify web element
		WebElement element = driver.findElement(By.xpath("//span[text()='(Today)']"));
		
		//explicit wait command
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.elementToBeClickable(element));
		element.click();

	}

}

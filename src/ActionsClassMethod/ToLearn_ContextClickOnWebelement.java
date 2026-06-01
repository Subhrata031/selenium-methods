package ActionsClassMethod;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ToLearn_ContextClickOnWebelement {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//create object for Chrome Driver
		WebDriver driver=new ChromeDriver();
								
		//implicit wait command
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));//second line of code
												
		//maximize the browser
		driver.manage().window().maximize();//3rd line of code
								
		//navigate to url
		driver.get("https://doodles.google/");
				
		//hard wait
		Thread.sleep(5000);
								
		//create object for action class
		Actions act= new Actions(driver);
		
		// identify the web element and store 
		WebElement rightClick = driver.findElement(By.xpath("//a[@href='/about/']"));
		
		//hard wait
		Thread.sleep(2000);
		
		//right click on webpage using contextClick()
		act.contextClick(rightClick).perform();
				
	}

}

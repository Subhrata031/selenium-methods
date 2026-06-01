package ActionsClassMethod;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ToLearn_scrollToElementMethod {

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
		
		//create object for action class
		Actions act= new Actions(driver);
		
		//identify the webelement and store
		WebElement scrollingelement = driver.findElement(By.xpath("//a[text()='Privacy Policy']"));
		
		//hard wait
		Thread.sleep(3000);
		
		//call scrollToElement method
		act.scrollToElement(scrollingelement).perform();

		//hard wait
		Thread.sleep(3000);
		
		//click on web element
		scrollingelement.click();
	}

}

package ActionsClassMethod;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ToLearn_ClickHoldReleaseWebelement {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//create object for Chrome Driver
		WebDriver driver=new ChromeDriver();
												
		//implicit wait command
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));//second line of code
																
		//maximize the browser
		driver.manage().window().maximize();//3rd line of code
												
		//navigate to url
		driver.get("https://www.zepto.com/");
								
		//hard wait
		Thread.sleep(1000);
		
		// identify the web element and store 
	     driver.findElement(By.xpath("//img[@src='https://cdn.zeptonow.com/production/cms/category/38047553-95f3-47c6-a1ff-4794e1227d3a.png?tr=f-webp']")).click();
				
												
		//create object for action class
		Actions act= new Actions(driver);
		
	
		WebElement element = driver.findElement(By.xpath("//img[@alt='FlowerAura Wine Wrapped 8 Red Roses']"));

		//right click and hold on webpage using Click and hold()
		act.clickAndHold(element).perform();
				
		//hard wait
		Thread.sleep(5000);
				
		//Release the web page
		act.release(element).perform();
	}

}

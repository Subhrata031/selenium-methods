package ActionsClassMethod;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ToLearn_DragandDrop {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//create object for Chrome Driver
		WebDriver driver=new ChromeDriver();
												
		//implicit wait command
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));//second line of code
																
		//maximize the browser
		driver.manage().window().maximize();//3rd line of code
												
		//navigate to url
		driver.get("https://demoqa.com/droppable/");
								
		//hard wait
		Thread.sleep(1000);
						
		//create object for action class
		Actions act= new Actions(driver);
		
		//identify source element web element
		WebElement srcelement = driver.findElement(By.xpath("//div[@id='draggable']"));
		
		//hard wait
		Thread.sleep(4000);
		
		WebElement targetelement = driver.findElement(By.xpath("//p[text()='Drop here'][1]"));
		
		//hard wait
		Thread.sleep(4000);
				
		//drag and drop by source element and target element
		act.dragAndDrop(srcelement, targetelement).perform();
		
		
	}

}

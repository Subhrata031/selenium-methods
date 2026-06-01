package ActionsClassMethod;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ToLearn_ClickHoldreleaseWebpage {

	public static void main(String[] args) throws InterruptedException 
 {
		// TODO Auto-generated method stub
		//create object for Chrome Driver
		WebDriver driver=new ChromeDriver();
								
		//implicit wait command
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));//second line of code
												
		//maximize the browser
		driver.manage().window().maximize();//3rd line of code
								
		//navigate to url
		driver.get("https://excalidraw.com/");
				
		//hard wait
		Thread.sleep(1000);
								
		//create object for action class
		Actions act= new Actions(driver);
		
		//right click and hold on webpage using Click and hold()
		act.clickAndHold().perform();
		
		//hard wait
		Thread.sleep(5000);
		
		//Release the web page
		act.release().perform();
		
	}

}

package ActionsClassMethod;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ToLearn_scrollToAmountMethod {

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
		
		//hard wait
		Thread.sleep(3000);
		
		//call scrollByAmount(int x,int y)
		act.scrollByAmount(0, 500).perform();
		
		//hard wait
		Thread.sleep(3000);
		
		act.scrollByAmount(0, 500).perform();
		
		//hard wait
		Thread.sleep(3000);
		
		act.scrollByAmount(0, -500).perform();
		
	}

}

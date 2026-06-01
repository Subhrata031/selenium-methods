package JavaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearn_JSEscrollby {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//create object for chrome driver
		WebDriver driver=new ChromeDriver();
				
		//implicit wait command
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));//second line of code
										
		//maximize the browser
		driver.manage().window().maximize();
		
		//navigate to url
		driver.get("https://doodles.google/");
		
		//hard wait
		Thread.sleep(2000);
		
		//step1:type cast driver into JavascriptExecutor instance
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		//step2:call executeScript() and pass the argument
		js.executeScript("window.scrollBy(0,900)");
		
		Thread.sleep(1000);
		
		js.executeScript("window.scrollBy(0,900)");
		
		Thread.sleep(1000);
		
		js.executeScript("window.scrollBy(0,-900)");
		
	}

}

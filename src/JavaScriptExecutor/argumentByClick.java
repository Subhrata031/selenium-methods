package JavaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class argumentByClick {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//create object for chrome driver
		WebDriver driver=new ChromeDriver();
						
		//implicit wait command
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));//second line of code
												
		//maximize the browser
		driver.manage().window().maximize();
				
		//navigate to url
		driver.get("https://codepen.io/nxworld/pen/dPryQK");
		
		//identify and store the frame element
		WebElement frameElement = driver.findElement(By.xpath("//iframe[@id='result']"));
				
		//switch to frame
		driver.switchTo().frame(frameElement);
				
				
		//hard wait
		Thread.sleep(2000);
				
		
		WebElement element=driver.findElement(By.xpath("//input[@placeholder='disabled - default style']"));
		
		//step1:type cast driver into JavascriptExecutor instance
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		//step2:call executeScript() and pass the argument
		js.executeScript("arguments[0].value='hello world'",element);		
				
				
		
	}

}

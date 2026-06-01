package dropdown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ToLearn_getOptions_and_isMultipleMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		//create object for Chrome Driver
				WebDriver driver=new ChromeDriver();
				
		//implicit wait command
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));//second line of code
								
		//maximize the browser
		driver.manage().window().maximize();//3rd line of code
				
		//navigate to url
		driver.get("https://demoqa.com/select-menu");
				
		//identify dropdown and store it
		WebElement daydropdown = driver.findElement(By.xpath("//select[@id='cars']"));
								
		//create object for select class
		Select sc=new Select(daydropdown);
		
		//hard wait
		Thread.sleep(2000);
		
		//verify drop is multi select dropdown or not
		System.out.println(sc.isMultiple());
		
		//capture all options present in dropdown
		List<WebElement> options=sc.getOptions();
		
		//iterate
		for(WebElement webelement : options) {
			
			System.out.println(webelement.getText());
			Thread.sleep(1000);
			
		}
								
				
		
				
				
				
				
				
				
				
				
				
				

			}

		}

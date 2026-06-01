package dropdown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ToLearn_SelectClass {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		//create object for Chrome Driver
		WebDriver driver=new ChromeDriver();
		
		//implicit wait command
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));//second line of code
				
		//maximize the browser
		driver.manage().window().maximize();//3rd line of code
		
		//navigate to url
		driver.get("https://www.facebook.com/r.php/");
		
		//identify dropdown and store it
		WebElement daydropdown = driver.findElement(By.xpath("//div[text()='Select Option']"));
		
		//create object for select class
		Select sc=new Select(daydropdown);
		
		//hard wait
		Thread.sleep(2000);
		
		//select option using index value
		sc.selectByIndex(5);
				

	}

}

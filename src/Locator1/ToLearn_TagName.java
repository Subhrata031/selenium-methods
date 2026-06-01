package Locator1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearn_TagName {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		//create object for chromeDriver class
		WebDriver driver=new ChromeDriver();
		
		//maximize the browser
		driver.manage().window().maximize();
		
		//navigate to url
		driver.get("https://demowebshop.tricentis.com/login");
		
		//identify the all web elements present developed using <a> using tagName and findElement
		List<WebElement> allElements = driver.findElements(By.tagName("a"));
		
		//iterate all elements one by one
		for (WebElement webElement : allElements) {
			
			//capture the text present in webElement
			String text = webElement.getText();
			
			//printing the text
			System.out.println(text);
			
			//hard wait
			Thread.sleep(1000);
			
			
		}
		
		

	}

}

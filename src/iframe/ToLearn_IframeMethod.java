package iframe;

import java.time.Duration;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import Locator.GetText;

public class ToLearn_IframeMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//create object of chromedriver
		WebDriver driver=new ChromeDriver();
		
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//maximize the browser
		driver.manage().window().maximize();
		
		//navigate to url
		driver.get("https://the-internet.herokuapp.com/iframe");
		
		//hard wait
		Thread.sleep(2000);
		
		//closing model popup
		driver.findElement(By.xpath("//div[@aria-label='Close']")).click();
		
		//identify and store the frame element
		WebElement frameElement = driver.findElement(By.xpath("//iframe[@id='mce_0_ifr']"));
		
		//switch to frame
		driver.switchTo().frame(frameElement);
		
		//capture and print text of a web element inside frame
		String framecontent = driver.findElement(By.tagName("p")).getText();
		System.out.println(framecontent);
		
		//transferring the control back to main page
		driver.switchTo().parentFrame();
		
		//identify and click on Elemental Selenium link
		driver.findElement(By.xpath("//a[text()='Elemental Selenium']")).click();
		//switch to new window
		String mainWindow = driver.getWindowHandle();
		Set<String> allwindows = driver.getWindowHandles();
		
		for(String window : allwindows) {
			if(!window.equals(allwindows)) {
				driver.switchTo().window(window);
			}
		}
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[contains(text(),'Take me to the tips! ')]")).click();
		System.out.println(driver.getTitle());
		driver.switchTo().parentFrame();
		Actions act=new Actions(driver);
		 WebElement ScrolledElement = driver.findElement(By.xpath("//a[text()='Selenium Docs']"));
		 act.scrollToElement(ScrolledElement).perform();
		 ScrolledElement.click();
		 Set<String> allSessionIds = driver.getWindowHandles();
		 for(String currentID:allSessionIds) {
			 driver.switchTo().window(currentID);
	
			String Title = driver.getTitle();
			if(Title.equals("The Selenium Browser Automation Project")) {
				break;
			}
		 }
		 System.out.println(driver.getTitle());
		 Thread.sleep(2000);
		 WebElement BrightElement = driver.findElement(By.xpath("//img[@alt='Bright Data']"));
		 Actions acts=new Actions(driver);
		 acts.scrollToElement(BrightElement).perform();
		
		String p1 = driver.findElement(By.xpath("//img[@title='BrowserStack']")).getAttribute("title");
		System.out.println(p1);
		
		String p2 = driver.findElement(By.xpath("//img[@title='Sauce Labs']")).getAttribute("title");
		System.out.println(p2);
		
		String p3 = driver.findElement(By.xpath("//img[@title='TestMu AI (formerly LambdaTest)']")).getAttribute("title");
		System.out.println(p3);
		
		String p4 = driver.findElement(By.xpath("//img[@title='Applitools']")).getAttribute("title");
		System.out.println(p4);
		
		String p5 = driver.findElement(By.xpath("//img[@title='Bright Data']")).getAttribute("title");
		System.out.println(p5);
		
		String p6 = driver.findElement(By.xpath("//img[@title='Thordata']")).getAttribute("title");
		System.out.println(p6);
		
		
		
		}

}

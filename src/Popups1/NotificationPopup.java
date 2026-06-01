package Popups1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class NotificationPopup {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		//step-1:create object for ChromeOption class
		ChromeOptions settings=new ChromeOptions();
		
		//step-2:call addArguments(String args)and pass
		settings.addArguments("--disable-notifications ");
		settings.addArguments("--start-maximized");
		//settings.addArguments("--headless");
		settings.addArguments("--incognito");
		
		//step-3:pass the setting reference into the constructor of browser driver
		//while creating object for browser class
		WebDriver driver=new ChromeDriver(settings);
		
		//maximize the browser
		//driver.manage().window().maximize();
		
		//implicit wait
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//navigate to url
	    driver.get("https://permission.site/");
	    
	    //hard wait
	    Thread.sleep(2000);
	    
	    //click on notification button
	    driver.findElement(By.xpath("//button[@id='notifications']")).click();
	    
	    //print title
	    driver.getTitle();
	    

	}

}

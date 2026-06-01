package Popups1;

import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearn_ChildWindow_Popup {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		
		//maximize the browser
		driver.manage().window().maximize();
		
		//navigate to url
		driver.get("https://demowebshop.tricentis.com/");
		
		//capture parent session id
		String parentsessionId = driver.getWindowHandle();
		
		System.out.println("Parent Id:"+parentsessionId);
		
		// click on twitter
		driver.findElement(By.xpath("//a[@target='_blank' and text()='YouTube']")).click();
		
		//capture all session id
		Set<String> allsessionID = driver.getWindowHandles();
		
		//iterate
		for(String currentid : allsessionID) {
			
		System.out.println(currentid);	
			
		//transfer driver control using switchTo(String session_id)
		driver.switchTo().window(currentid);
		
		//capture title
		
		String title = driver.getTitle();
		
		if(! title.equals("Demo Web Shop")) {
			break;
		}
			
	}
		//capture title
		System.out.println(driver.getTitle());
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@name='search_query']")).sendKeys("songs");
	}

}

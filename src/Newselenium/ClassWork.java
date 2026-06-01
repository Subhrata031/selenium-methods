package Newselenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassWork {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//Lunch chrome driver
		WebDriver driver=new ChromeDriver();
		//maximize the browser
		driver.manage().window().maximize();
		//navigate to facebook signup page
		driver.get("https://www.facebook.com/");
		//capture the current url
		System.out.println(driver.getCurrentUrl());
		//wait for 3 second
		Thread.sleep(3000);
		//capture the title
		System.out.println(driver.getTitle());
		//close the browser using quit
		driver.quit(); 
		
		
		

	}

}

package Newselenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassWork1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//lunch chrome browser
		WebDriver driver=new ChromeDriver();
		//maximize browser
		driver.manage().window().maximize();
//		//wait for 7 sec
//		Thread.sleep(7000);
		//navigate to url-flipkar.com
		driver.get("https://www.flipkart.com/");
		Thread.sleep(9000);
		//click multiple products
		//print current url,title,sourcecode
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		System.out.println(driver.getPageSource());
		//change the fullscreen mode
		driver.manage().window().minimize();
		//close the browser
		driver.quit();
		
		

	}

}

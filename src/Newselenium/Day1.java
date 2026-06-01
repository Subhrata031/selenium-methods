package Newselenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Day1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//Lunch ChromeBrowser
		//ChromeDriver driver=new ChromeDriver();
		//EdgeDriver driver=new EdgeDriver();
		//FirefoxDriver driver=new FirefoxDriver();
		//first line of code
		WebDriver Driver=new ChromeDriver();
		//Navigate to url
	Driver.get("https://www.selenium.dev/");
		//capture title
		//String title=Driver.getTitle();
	//hard wait
	Thread.sleep(3000);
		//printing the title
		//System.out.println(Driver.getTitle() );
	
	//System.out.println(Driver.getCurrentUrl());
System.out.println(Driver.getPageSource());
		
		

	}

}

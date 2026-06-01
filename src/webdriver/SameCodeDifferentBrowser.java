package webdriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SameCodeDifferentBrowser {

	public static void test(ChromeDriver driver) {
		// TODO Auto-generated method stub
		driver.manage().window().maximize();
		driver.get("https://www.google.com");
		System.out.println("title is:"+driver.getTitle() );
		if(driver.getTitle().equals("Google"))
			System.out.println("title is validated");
		System.out.println("url is:"+driver.getCurrentUrl());
		driver.quit();

	}
	public static void test(EdgeDriver driver)
	{
		driver.manage().window().maximize();
		driver.get("https://www.google.com");
		System.out.println("title is:"+driver.getTitle() );
		if(driver.getTitle().equals("Google"))
			System.out.println("title is validated");
		System.out.println("url is:"+driver.getCurrentUrl());
		driver.quit();

	}
	public static void test(FirefoxDriver driver)
	{
		driver.manage().window().maximize();
		driver.get("https://www.google.com");
		System.out.println("title is:"+driver.getTitle() );
		if(driver.getTitle().equals("Google"))
			System.out.println("title is validated");
		System.out.println("url is:"+driver.getCurrentUrl());
		driver.quit();
	}
	public static void main(String[]args) {
		ChromeDriver chromeDriver=new ChromeDriver();
		test(chromeDriver);
		
		EdgeDriver edgeDriver=new EdgeDriver();
		test(edgeDriver);
		
		FirefoxDriver firefoxDriver=new FirefoxDriver();
		test(firefoxDriver);
	}
}

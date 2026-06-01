package webdriver;

import org.openqa.selenium.Point;

import org.openqa.selenium.chrome.ChromeDriver;

public class GetSetBrowserPosition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		System.out.println(driver.manage().window().getPosition());
		Point p=new Point(100,100);
		driver.manage().window().setPosition(p);

	}

}

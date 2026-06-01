package Newselenium;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SetPositionMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//create object for ChromeDriver class
		WebDriver driver =new ChromeDriver();
		
		Point lunchedPosition=driver.manage().window().getPosition();
		//print the position
		System.out.println(lunchedPosition);
		
		//maximize browser
		driver.manage().window().maximize();
		//capture position
		Point point1=driver.manage().window().getPosition();
		//printing statement
		System.out.println(point1);
		
		//approach 1 
		//create object for Point class in selenium
		Point point = new Point(-500,20);
		
		//call the setPosition()
		driver.manage().window().setPosition(point);
		
		//capture position
		Point afterSettingPosition= driver.manage().window().getPosition();
		
		//printing statement
		System.out.println(afterSettingPosition);
		
		
		

	}

}

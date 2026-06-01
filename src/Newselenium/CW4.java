package Newselenium;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CW4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		System.out.println(driver.manage().window().getPosition());
		driver.manage().window().fullscreen();
		Point point=new Point(78,148);
		System.out.println(point);
		driver.manage().window().fullscreen();
		Point position=driver.manage().window().getPosition();
		System.out.println(position);
		System.out.println(position.getX());
		System.out.println(position.getY());
		
		

	}

}

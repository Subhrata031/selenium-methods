package Newselenium;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class To_Learn_setPosition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		//setting point reference
		//Point point=new Point(45,150);
		//calling setposition
		driver.manage().window().setPosition(new Point(150,250));
		
		
		
		
		

	}

}

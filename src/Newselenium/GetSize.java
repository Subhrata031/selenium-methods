package Newselenium;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetSize {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Lunching browser
		WebDriver driver=new ChromeDriver();
		
		//capture the size of the browser
		Dimension size=driver.manage().window().getSize();
		System.out.println(size);
		
		//capture the width
		System.out.println(size.getWidth());
		
		//capture the height
		System.out.println(size.getHeight());
	}

} 

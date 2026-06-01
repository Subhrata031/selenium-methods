package Popups1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearn_AuthenticationPopups {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		//create object for chrome driver class
		WebDriver driver=new ChromeDriver();
		
		//hard wait
		Thread.sleep(3000);
		
		//navigate to url
		driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
		
		

	}

}

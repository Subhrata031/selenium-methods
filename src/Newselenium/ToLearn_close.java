package Newselenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearn_close {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.selenium.dev/");
		//hard wait
		Thread.sleep(5000);
		//close the browser  
		//driver.close();
		driver.quit();
		

	}

}

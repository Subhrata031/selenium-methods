package Newselenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CW3 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.myntra.com/");
		String actualResult=driver.getCurrentUrl();
		//verify the url
		if(actualResult)
		driver.manage().window().fullscreen();
		System.out.println(driver.getTitle());
		Thread.sleep(3000);
		driver.manage().window().minimize();
		Thread.sleep(2000);
		driver.close();

	}

}

package navigateMethodFromWebDriver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearn_toStringUrl {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//create object for ChromeDriver class
		WebDriver driver=new ChromeDriver();
		
		//maximize the browser
		driver.manage().window().maximize();
		
		//navigate the url
		driver.navigate().to("https://www.shoppersstack.com/");
		
		//driver.get("https://www.shoppersstack.com/");
		//close the browser
		driver.quit();
		

	}

}

package navigateMethodFromWebDriver;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearn_toLearn_toURLurlMethod {

	public static void main(String[] args) throws MalformedURLException {
		// TODO Auto-generated method stub
		
		//create object for ChromeDriver class
		WebDriver driver=new ChromeDriver();
		
		//maximize browser
		driver.manage().window().maximize();
		
		//navigate to url using to(URL Url)
		//driver.navigate().to(new URL("https://www.youtube.com/"));
		
		URL url=new URL("https://www.irctc.co.in/nget/train-search");
		driver.navigate().to(url);
		
		//close browser
		driver.quit();

	}

}
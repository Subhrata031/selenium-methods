package navigateMethodFromWebDriver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ForwardMethodFromWebDriver {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		//hard wait
		Thread.sleep(2000);
		
		//maximize browser
		driver.manage().window().maximize();
		//hard wait
		Thread.sleep(2000);
				
		//lunch the url
		driver.get("https://www.selenium.dev/");
		//hard wait
		Thread.sleep(2000);
		
		//perform backward operation
		driver.navigate().back();
		
		//hard wait
		Thread.sleep(2000);
			
		//perform forward operation
		driver.navigate().forward();
		//hard wait
		Thread.sleep(2000);
		
		//perform refresh operation
		driver.navigate().refresh();
		
			
				
		

	}

}

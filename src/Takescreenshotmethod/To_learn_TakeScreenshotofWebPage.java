package Takescreenshotmethod;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class To_learn_TakeScreenshotofWebPage {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		
		//create object foe ChromeDriver class
		WebDriver driver=new ChromeDriver();
		
		//navigate to url
		driver.get("https://www.flipkart.com/");
		
		
		String Time = LocalDateTime.now().toString().replace(":", "_");
		System.out.println(Time);

		
		//Type casting driver reference into TakeScreenshot reference
		TakesScreenshot ts = (TakesScreenshot)driver;
		
		//call getScreenshotAs() and store that in local variable
		File temp = ts.getScreenshotAs(OutputType.FILE);
		
		//create file type object with .png extension
		File dest = new File("C:\\Users\\chhat\\OneDrive\\Desktop\\selenium\\BasicsofAutomation\\errorshots\\img"+Time+".png");
		
		//copy the temp file into destination file
		FileHandler.copy(temp, dest);
		
	}

}

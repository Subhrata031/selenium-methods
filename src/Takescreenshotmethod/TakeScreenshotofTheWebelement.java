package Takescreenshotmethod;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class TakeScreenshotofTheWebelement {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		
		//create object foe ChromeDriver class
		WebDriver driver=new ChromeDriver();
		
		//maximize the browser
		driver.manage().window().maximize();
		
		//navigate to url
		driver.get("https://demowebshop.tricentis.com/");
		
		//hard wait
		Thread.sleep(4000);
		
		//identify webelement and store it in local variable
		WebElement text = driver.findElement(By.xpath("//img[@alt='Picture of $25 Virtual Gift Card']"));
		
		//hard wait
		Thread.sleep(6000);
		
		//call getScreenshotAs() and store it in local variable
		File temp=text.getScreenshotAs(OutputType.FILE);
		
		//capture current date and time
		String Time = LocalDateTime.now().toString().replace(":", "_");
		
		//create file type object with .png  extension and store it in local variable
		File dest = new File("C:\\Users\\chhat\\OneDrive\\Desktop\\selenium\\BasicsofAutomation\\errorshots\\image"+Time+".png");
		
		//copy temp to dest
		FileHandler.copy(temp,dest);
		
				

	}

}

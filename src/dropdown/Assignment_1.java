package dropdown;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class Assignment_1 {

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub
		
		//create object for chrome driver
		WebDriver driver=new ChromeDriver();
		
		//implicit wait command
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));//second line of code
								
		//maximize the browser
		driver.manage().window().maximize();//3rd line of code
						
		//navigate to url
		driver.get("https://www.facebook.com/");
		
		//click on create account button
		driver.findElement(By.xpath("//a[@href='/r.php?entry_point=login']")).click();
		
		//identify day and store it
		WebElement Day = driver.findElement(By.xpath("//select[@id='day']"));
		
		//create object for select class
		Select sc=new Select( Day);
		//hard wait
		Thread.sleep(2000);
						
		//select option using index value
		sc.selectByIndex(2);
		
		//identify month and store it
		WebElement month = driver.findElement(By.xpath("//select[@id='month']"));
		
		//create object for select class
		Select sc1=new Select( month);
		//hard wait
		Thread.sleep(2000);
						
		//select option using index value
		sc1.selectByValue("4");
		
		//identify year and store it
		WebElement year = driver.findElement(By.xpath("//select[@id='year']"));

		//create object for select class
		Select sc2=new Select(year);
		//hard wait
		Thread.sleep(2000);
						
		//select option using index value
		sc2.selectByVisibleText("2019");
		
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

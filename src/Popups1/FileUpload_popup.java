package Popups1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload_popup {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		//create object for chrome driver class
		WebDriver driver=new ChromeDriver();
				
		driver.manage().window().maximize();
		
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				
		//navigate to url
		driver.get("https://smallpdf.com/compress-pdf");
				
		//hard wait
		Thread.sleep(3000);
		
		//identify input type="file"
		driver.findElement(By.xpath("//input[@type='file']"))
		.sendKeys("C:\\Users\\chhat\\OneDrive\\Desktop\\FileUploadPopup.docx");

	}

}

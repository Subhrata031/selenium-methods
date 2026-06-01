package Popups1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearn_HiddenDivisionPopup {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		//create object for chrome driver class
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		//navigate to url
		driver.get("https://www.airasia.com/en/gb");
		
		//hard wait
		Thread.sleep(6000);
		
		//click depart data option
		driver.findElement(By.xpath("//p[text()='Depart']")).click();
		
		//hard wait
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//div[@id='div-2026-2-4']")).click();
		
		//hard wait
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//div[@id='div-2026-2-18']")).click();
		
		//hard wait
		Thread.sleep(3000);
				
		driver.findElement(By.xpath("//a[text()='Confirm']")).click();
				
		

	}

}

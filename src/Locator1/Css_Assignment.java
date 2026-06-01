package Locator1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Css_Assignment {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.amazon.com/");
         Thread.sleep(1000);
         
		driver.findElement(By.cssSelector("[id='twotabsearchtextbox']")).sendKeys("shoes");
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("#nav-search-submit-button")).click();
         Thread.sleep(1000);
         driver.findElement(By.cssSelector("[data-image-index='1']")).click();
         Thread.sleep(1000);
//         driver.findElement(By.cssSelector("[title='See All Buying Options']")).click();
//         Thread.sleep(1000);
         driver.findElement(By.cssSelector("[title='See All Buying Options']")).click();

         


	}

}

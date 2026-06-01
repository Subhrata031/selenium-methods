package Locator1;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpath_Assihnment {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//lunch the browser
		WebDriver driver=new ChromeDriver();
		
	//maximize the browser
		driver.manage().window().maximize();
		//navigate to url
		driver.get("https://www.amazon.com/");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("Lenovo Legion Tower 5i gaming pc");
		driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[@class='a-link-normal s-line-clamp-2 puis-line-clamp-3-for-col-4-and-8 s-link-style a-text-normal']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[@id='a-autoid-0-announce']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[@id='quantity_2']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id='add-to-cart-button']")).click();
		Thread.sleep(1000);
		String title = driver.getTitle();
		System.out.println(title);
		Thread.sleep(1000);
		driver.close();
	}	

}

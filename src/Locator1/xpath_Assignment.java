 package Locator1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpath_Assignment {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.apollopharmacy.in/");
		Thread.sleep(4000);
		driver.findElement(By.xpath("//a[@href='/shop-by-health-conditions/cardiac']")).click();
		Thread.sleep(4000);
		driver.findElement(By.xpath("//a[@href='/otc/omron-b-p-monitor-hem-7121j?doNotTrack=true']")).click();
		Thread.sleep(4000);
		driver.findElement(By.xpath("//span[text()='Add to Cart']")).click();
		Thread.sleep(4000);
		driver.findElement(By.xpath("//span[text()='View Cart']")).click();
		Thread.sleep(4000);
		driver.findElement(By.xpath("//button[@title='Proceed']")).click();
		Thread.sleep(4000);
		driver.findElement(By.xpath("//span[@aria-label='close button']")).click();
		Thread.sleep(4000);
		driver.findElement(By.xpath("//div[@class='dustbicIcon__ZxLJZ MedicineProductCard_deleteIcon__LWTJ9']")).click();
		driver.findElement(By.xpath("//a[text()='Find Doctors']")).click();
		Thread.sleep(4000);
		driver.findElement(By.xpath("//a[@href='/doctors/general-physician-internal-medicine-specialists-in-bengaluru-scity']")).click();

}

}
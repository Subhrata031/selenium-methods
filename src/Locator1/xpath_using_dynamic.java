package Locator1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpath_using_dynamic {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		String idvalue ="pollanswers-2";
		driver.findElement(By.xpath("//input[@id='"+idvalue+"']")).click();
		Thread.sleep(2000);
		String idvalues ="small-searchterms";
		driver.findElement(By.xpath("//input[@id='"+idvalues+"']")).click();

	}

}

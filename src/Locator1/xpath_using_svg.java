package Locator1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpath_using_svg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.booking.com/");
		driver.findElement(By.xpath("//span[@class='fc70cba028 c2a70a5db2 bc7d708ceb']/child::*[name()='svg']")).click();
		driver.findElement(By.xpath("//span[@class='fc70cba028 f823b234fe ca6ff50764']/child::*[name()='svg']")).click();
	}

}

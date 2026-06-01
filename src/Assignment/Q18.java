package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Q18 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://www.instagram.com/");
		Thread.sleep(5000);

		driver.findElement(By.cssSelector("input[aria-label='Phone number, username, or email']")).sendKeys("Subhrata");
		driver.findElement(By.cssSelector("input[aria-label='Password']")).sendKeys("qwerty123");

	}
}

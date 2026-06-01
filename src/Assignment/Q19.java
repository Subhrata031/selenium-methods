package Assignment;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;



public class Q19 {

	public static void main(String[] args) throws InterruptedException{
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.instagram.com");
		Thread.sleep(5000);
		driver.findElement(By.cssSelector("[aria-label='Phone number, username, or email']")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("[aria-label='Phone number, username, or email']")).sendKeys("7893966685");
	}

}

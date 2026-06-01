package Assignment;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Q2 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://online.actitime.com/it1/login.do");
		driver.manage().window().maximize();
		driver.findElement(By.id("username")).sendKeys("ccloudproject2025@gmail.com");
		driver.findElement(By.name("pwd")).sendKeys("Cloud@2025");

	}

}

package Assignment;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;

public class Q37 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://online.actitime.com/it21/login.do");
		driver.findElement(By.id("username")).sendKeys("shaktimishra6997@gmail.com");
		driver.findElement(By.name("pwd")).sendKeys("shakti123");
		driver.findElement(By.id("loginButton")).click();
		Thread.sleep(7000);
		driver.findElement(By.xpath("//span[text()='List Management']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[text()='Types of Work']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//div[text()='New Type']")).click();
		driver.findElement(By.id("title")).sendKeys("monitor");
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[o].click()",driver.findElement(By.xpath("//span[text()='Save']")));		
		Thread.sleep(3000);
		//driver.findElement(null)

	}

}

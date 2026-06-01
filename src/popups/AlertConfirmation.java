package popups;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class AlertConfirmation {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://online.actitime.com/it21/login.do");
		driver.findElement(By.id("username")).sendKeys("shaktimishra6997@gmail.com");
		driver.findElement(By.name("pwd")).sendKeys("shakti123");
		driver.findElement(By.id("loginButton")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//span[text()='Tasks']")).click();
		driver.findElement(By.xpath("//div[@class='addNewButton']")).click();	
		driver.findElement(By.xpath("//div[text()='New Customer']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("(//input[@placeholder='Enter Customer Name'])[2]")).sendKeys("Subhrata");
		driver.findElement(By.xpath("//div[Aclass='greyButton cancelBtn']")).click();
		driver.findElement(By.xpath("//div[@class='cancelBtn greyButton']")).click();	

	}

}

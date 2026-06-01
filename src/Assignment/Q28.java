package Assignment;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;


public class Q28 {

	public static void main(String[] args) throws InterruptedException{
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://online.actitime.com/it1/login.do");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[contains(text(),'Forgot your password?')]")).click();

	}

}

package Assignment;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Q9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.netflix.com/in/");
		
		driver.findElement(By.linkText("Sign In")).click();
		driver.findElement(By.id(":r0:")).sendKeys("7853008551");
		

	}

}

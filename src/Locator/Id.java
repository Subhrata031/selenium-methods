package Locator;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;


public class Id {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		//locate the username element
		WebElement username=driver.findElement(By.id("email"));
		//perform operation on the element
		username.sendKeys("nandini");//String argument
		StringBuffer buffer=new StringBuffer("das");
		username.sendKeys(buffer);//StringBuffer argument
		StringBuilder builder=new StringBuilder("developer");
		username.sendKeys(builder);//StringBuilder argument
		//code optimization
		driver.findElement(By.id("email")).sendKeys("noester");
		
	}

}
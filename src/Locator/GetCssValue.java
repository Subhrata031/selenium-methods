package Locator;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;
public class GetCssValue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
		WebElement username=driver.findElement(By.id("email"));
		System.out.println("font size:"+username.getCssValue("font-size"));
		System.out.println("font family:"+username.getCssValue("font-family"));
		System.out.println("color:"+username.getCssValue("color"));
		System.out.println("border width:"+username.getCssValue("border-width"));
		

	}

}

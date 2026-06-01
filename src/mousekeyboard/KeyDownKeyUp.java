package mousekeyboard;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class KeyDownKeyUp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
		WebElement forgotPassword=driver.findElement(By.xpath("//a[text()='Forgotten password?']"));
		Actions actions=new Actions(driver);
		// actions.keyDown(Keys.CONTROL).click(forgotPassword).click().keyUp(Keys.CONTROL).perform();
		actions.keyDown(Keys.CONTROL).moveToElement(forgotPassword).click().keyUp(Keys.CONTROL).perform();
	}

}

package mousekeyboard;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Pause {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
		driver.findElement(By.xpath("(//a[@role='button'])[2]")).click();
		Actions actions=new Actions(driver);
		actions.pause(3000).perform();
		actions.sendKeys(Keys.TAB).pause(2000).sendKeys("Subha").sendKeys(Keys.TAB).pause(2000).sendKeys("das").perform();


	}

}

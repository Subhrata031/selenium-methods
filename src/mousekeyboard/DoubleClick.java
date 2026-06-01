package mousekeyboard;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class DoubleClick {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui/button/buttonDouble?sublist=2");
		Thread.sleep(5000);
		WebElement yesButton=driver.findElement(By.id("btn_a"));
		Actions actions=new Actions(driver);
		actions.doubleClick(yesButton).perform();

	}

}
 
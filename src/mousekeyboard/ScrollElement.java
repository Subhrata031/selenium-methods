package mousekeyboard;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ScrollElement {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.myntra.com");
		WebElement trackorderLink=driver.findElement(By.xpath("(//a[text()='Track Orders'])[2]"));
		Actions actions=new Actions(driver);
		actions.scrollToElement(trackorderLink).perform();
	}

}

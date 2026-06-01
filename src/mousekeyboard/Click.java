package mousekeyboard;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Click {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		WebElement forgottenPassword=driver.findElement(By.xpath("//a[text()='Forgotten password?']"));;
		Actions actions=new Actions(driver);
		actions.click(forgottenPassword).perform();

	}

}

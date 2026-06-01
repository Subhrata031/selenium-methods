package Locator;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;

public class IsDisplayed_isEnabled_IsSelected {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://online.actitime.com/it1/login.do");
		WebElement checkbox=driver.findElement(By.id("keepLoggedInCheckBox"));
		System.out.println("checkbox is displayed:"+checkbox.isDisplayed());
		System.out.println("checkbox is enabled:"+checkbox.isEnabled());
		System.out.println("checkbox is selected(before click):"+checkbox.isSelected());
		checkbox.click();
		System.out.println("checkbox is selected(after click):"+checkbox.isSelected());
		

	}

}

package Assignment;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;

public class Q10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://login.yahoo.com/account/create");
		WebElement firstName=driver.findElement(By.id("username"));
		firstName.sendKeys("Sandeep");
		String value=firstName.getAttribute("value");
		System.out.println("Value inside First Name field: "+value);
		if(value.equals("Sandeep"))
			System.out.println("Value validation:PASS");
		else
			System.out.println("Value validation:FAIL");
		
		

	}

}

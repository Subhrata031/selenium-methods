package Locator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetTagName {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		WebElement username=driver.findElement(By.id("email"));
		System.out.println("tagname is:"+username.getTagName());
		if(username.getTagName().equals("input"))
			System.out.println("tag is validated");
		WebElement forgotpassword=driver.findElement(By.linkText("Forgotten password"));
		System.out.println("tagname is:"+forgotpassword.getTagName());
		if(forgotpassword.getTagName().equals("a"))
			System.out.println("tag is validated");

	}

}

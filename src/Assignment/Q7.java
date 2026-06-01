package Assignment;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Q7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
		WebElement link=driver.findElement(By.linkText("Create a Page"));
		System.out.println(link.getText());
		
		if(link.getText().equals("Create a Page"))
			System.out.println("VALIDATED");
		else
			System.out.println("NOT VALIDATED");
		
		

	}

}

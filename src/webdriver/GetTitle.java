package webdriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

public class GetTitle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.Google.com");
		if(driver.getTitle().equals("Google"))
			if(driver.getTitle().equalsIgnoreCase("Google"))
				if(driver.getTitle().contentEquals("Google"))
				if(driver.getTitle().contains("Goo"))
			System.out.println("title validated");
		else
			System.out.println("title not validated");
		
		
		
		

	}

}

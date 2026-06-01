package webdriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetPageSource {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		System.out.print(driver.getPageSource());
		
		if(driver.getPageSource().contains("facebook"))
			System.out.println("facebook text is present");
		
		

	}

}

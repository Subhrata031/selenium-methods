package webdriver;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetParticularCookie {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		Cookie cookie=driver.manage().getCookieNamed("AEC");
		if(cookie.getName().equals("AEC"))
			System.out.println("Validated");
		else
			System.out.println("not validated");
			
	}

}

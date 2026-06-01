package webdriver;
import java.util.Set;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Cookie;

public class GetCookie {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://www.google.com");
		Set<Cookie>allCookies=driver.manage().getCookies();
		System.out.println("no of cookies :"+allCookies.size());
		for(Cookie cookie:allCookies)
		{
			System.out.println("name:"+cookie.getName());
			System.out.println("value:"+cookie.getValue());
			System.out.println("domain:"+cookie.getDomain());
			System.out.println("expiry:"+cookie.getExpiry());
			System.out.println("path:"+cookie.getPath());
			
		}

}
}
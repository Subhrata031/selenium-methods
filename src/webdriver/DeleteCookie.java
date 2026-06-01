package webdriver;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.HashSet;
import java.util.Set;
public class DeleteCookie {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		Set<Cookie>allCookies=driver.manage().getCookies();
		
		for(Cookie cookie:allCookies)
		{
			System.out.println(cookie.getName());
		}
		driver.manage().deleteCookieNamed("NID");
		Set<Cookie>allCookies1=driver.manage().getCookies();
		Set<String>set=new HashSet<String>();
		for(Cookie cookie:allCookies)
		{
			set.add(cookie.getName());
		}
		if(set.contains("NID"))
			System.out.println("cookie ia not deleted");
		else
			System.out.println("cookie is deleted");

	}

}
	
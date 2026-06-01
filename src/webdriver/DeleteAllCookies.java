 package webdriver;
import java.util.Set;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.chrome.ChromeDriver;

public class DeleteAllCookies {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		Set<Cookie>cookies1=driver.manage().getCookies();
		System.out.println("set size before all delete:"+cookies1.size());
		driver.manage().deleteAllCookies();
		Set<Cookie>cookies2=driver.manage().getCookies();
		System.out.println("set size after all delete:" +cookies2);
		if(cookies2.size()==0)
			System.out.println("all the cookies are deleted");
		

	}

}

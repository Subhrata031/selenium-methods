package webdriver;
import java.util.Set;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Cookie;

public class ValidateAllCookies {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		Set<Cookie>allCookies=driver.manage().getCookies();
		System.out.println("no of cookies:"+allCookies);//2
		
		for(Cookie cookie:allCookies)
		{
			System.out.println("name:"+cookie.getName());//NID AEC
		}
		List<String>list=new ArrayList<String>();//created an empty ArrayList
		for(Cookie cookie:allCookies)//iteration inside the set
		{
			list.add(cookie.getName());
		}
		if(list.contains("NID") && list.contains("AEC"))
			System.out.println("validated");
		else
			System.out.println("not validated");
		
		System.out.println("..................................");
		
		List<String>list1=new ArrayList<String>();
		list1.add("AEC");
		list.add("NID");
		
		if(list1.equals(list))
			System.out.println("validated");
		else
			System.out.println("not validated");
		
		if(list1.containsAll(list))
			System.out.println("validated");
		else
			System.out.println("not validated");
			
	}

}

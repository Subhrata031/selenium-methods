package AssignmentSelenium;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assgn4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver Driver=new ChromeDriver();
		String url = Driver.getCurrentUrl();
		System.out.println(url);
		Driver.quit();

	}

}

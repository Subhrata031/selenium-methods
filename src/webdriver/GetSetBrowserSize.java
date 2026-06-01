package webdriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetSetBrowserSize {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		System.out.println(driver.manage().window().getSize());
		Dimension d=new Dimension(300,300);
		driver.manage().window().setSize(d);
		System.out.println(driver.manage().window().getSize());

	}

}

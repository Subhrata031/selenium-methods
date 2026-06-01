package webdriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MaximizeBroswer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().fullscreen();
		
	}

}

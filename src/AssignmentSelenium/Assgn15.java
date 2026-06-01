  package AssignmentSelenium;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assgn15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		System.out.println(driver.manage().window().getSize());
		System.out.println(driver.manage().window().getPosition());
		driver.manage().window().fullscreen();
		System.out.println(driver.manage().window().getSize());
		System.out.println(driver.manage().window().getPosition());
		Dimension dimension=new Dimension(773,329);
		System.out.println(dimension);
		Point point=new Point(600,400);
		System.out.println(driver.manage().window().getSize());
		System.out.println(driver.manage().window().getPosition());
		driver.quit();
		

	}

}

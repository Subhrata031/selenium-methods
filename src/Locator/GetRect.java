package Locator;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;

public class GetRect {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
		WebElement username=driver.findElement(By.id("email"));
		Rectangle rectangle=username.getRect();
		System.out.println(rectangle.getWidth());
		System.out.println(rectangle.getHeight());
		System.out.println(rectangle.getX());
		System.out.println(rectangle.getY());
		System.out.println("----------------------------------");
		System.out.println(rectangle.width);
		System.out.println(rectangle.height);
		System.out.println(rectangle.x);
		System.out.println(rectangle.y);
		System.out.println("------------------------------------");
		System.out.println(rectangle.getDimension());
		System.out.println(rectangle.getPoint());
		
		
		
		
	}

}

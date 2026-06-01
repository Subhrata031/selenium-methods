package Locator;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class xpathFunction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		
		//1.text()
		driver.findElement(By.xpath("//a[text()='Forgotten password?']"));
		//2.contains()
		driver.findElement(By.xpath("//a[contains(text(),'password')]"));
		//3.starts-with()
		driver.findElement(By.xpath("//a[starts-with(text(),'Forgotten')] "));
		//4.string-length()
		driver.findElement(By.xpath("//a[string-length()>15]"));
		//5.position()
		driver.findElement(By.xpath("//table[@id='table1']//tbody/tr[position()=3]"));

	}

}

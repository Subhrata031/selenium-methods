package mousekeyboard;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Slider {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://omayo.blogspot.com/p/page3.html");
		WebElement minSlider=driver.findElement(By.xpath("//a[@aria-labelledby='price-min-label']"));
		String stringMinSlider=minSlider.getDomAttribute("title");//200
		int intMinSlider=Integer.parseInt(stringMinSlider);//200
		Actions actions=new Actions(driver);
		while(intMinSlider<300)
		{
			actions.dragAndDropBy(minSlider,10, 0).perform();
			stringMinSlider=minSlider.getDomAttribute("title");
			intMinSlider=Integer.parseInt(stringMinSlider);
		}
	}

}

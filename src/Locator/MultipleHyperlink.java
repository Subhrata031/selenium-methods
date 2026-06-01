package Locator;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;

public class MultipleHyperlink {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/chhat/OneDrive/Desktop/selenium/BasicsofAutomation/src/Locator/hyper.html");
		List<WebElement>allHyperlinks=driver.findElements(By.tagName("a"));
		System.out.println("size of list is:"+allHyperlinks.size());
		for(int i=0;i<allHyperlinks.size();i++)
		{
			System.out.println(allHyperlinks.get(i).getText());
			System.out.println(allHyperlinks.get(i).getAttribute("href"));
		}
	}

}

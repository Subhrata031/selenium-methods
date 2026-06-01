package Locator;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;

public class MultipleCheckbox {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/chhat/OneDrive/Desktop/selenium/BasicsofAutomation/src/Autosuggestion/name.html"
				);
	List<WebElement>allCheckbox=driver.findElements(By.xpath("//input[@type='checkbox']"));
	System.out.println("size of list is:"+allCheckbox.size());
	//click on all checkboxes
	for(int i=0;i<allCheckbox.size();i++)
	{
		Thread.sleep(2000);
		allCheckbox.get(i).click();
	}
	//click on alternate checkboxes
	for(int i=1;i<allCheckbox.size();i+=2)
	{
		Thread.sleep(2000);
		allCheckbox.get(i).click();	
	}
	//click on alternate checkboxs in reverse order
	for(int i=allCheckbox.size()-2;i>=0;i-=2)
	{
		Thread.sleep(2000);
		allCheckbox.get(i).click();	
		
	}
}

}

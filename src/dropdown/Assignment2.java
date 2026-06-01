package dropdown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		//create object for Chrome Driver
		WebDriver driver=new ChromeDriver();
		
		//implicit wait command
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));//second line of code
						
		//maximize the browser
		driver.manage().window().maximize();//3rd line of code
		
		//navigate to url
		driver.get("https://demoqa.com/select-menu");
		
		//identify dropdown and store it
		WebElement daydropdown = driver.findElement(By.xpath("//select[@id='cars']"));
						
		//create object for select class
		Select sc=new Select(daydropdown);
						
		//hard wait
		Thread.sleep(2000);
						
		//select option using visual text
		sc.selectByValue("volvo");
				
		//hard wait
		Thread.sleep(2000);
		
		//deselect by index
		sc.deselectByIndex(0);
		
		//hard wait
		Thread.sleep(2000);
		
		//select option using index
		sc.selectByIndex(1);
		
		//hard wait
		Thread.sleep(2000);
		
		//deselect by visible text
		sc.deselectByVisibleText("Saab");
				
		//hard wait
		Thread.sleep(2000);
		
		//select by index
		sc.selectByIndex(0);
		
		//hard wait
		Thread.sleep(2000);
		
		//select by value
		sc.selectByValue("opel");
				
		//hard wait
		Thread.sleep(2000);
		
		//select by visible text
		sc.selectByVisibleText("Audi");
				
		//hard wait
		Thread.sleep(2000);
		
		//deselect all
		//sc.deselectAll();
		
		//capture first selected option
		WebElement firstselectedelement = sc.getFirstSelectedOption();
		System.out.println("First Select Option:");
		//printing statement
		System.out.println(firstselectedelement.getText());
		
		//capture all selected options
		List<WebElement> allselectelements = sc.getAllSelectedOptions();
		System.out.println("All selected option");
		//iterate the List<WebElement>
		for(WebElement webElement : allselectelements) {
			System.out.println(webElement.getText());
			Thread.sleep(2000);
		}
		
		
		
		
		
		
		
		
		
		

	}

}

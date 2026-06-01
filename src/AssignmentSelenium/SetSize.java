package AssignmentSelenium;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SetSize {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		 
		//create object for ChromeDriver class
		WebDriver driver=new ChromeDriver();
		
		//hard wait
		Thread.sleep(2000);
		//set size of the browser
		//create object for Dimension class
		Dimension dimension=new Dimension(500,600);
		
		//call setsize()
		driver.manage().window().setSize(dimension);
		
		//capture the size
		Dimension afterChangeSize=driver.manage().window().getSize();
		
		//print size
		System.out.println(afterChangeSize);
		
		//print height
		System.out.println(afterChangeSize.getHeight());
		
		//print width
		System.out.println(afterChangeSize.getWidth());

	}

}

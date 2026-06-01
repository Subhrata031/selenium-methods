package Newselenium;


import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class To_LearnSetSize {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		//capture and print size
		System.out.println(driver.manage().window().getSize());
		//maximize
		driver.manage().window().maximize();
		//capture and print size
		System.out.println(driver.manage().window().getSize());
		//set size to 700width and 500 height
		Dimension dimension=new Dimension(700,500);
		//capture nad print size
		driver.manage().window().setSize(dimension);
		System.out.println(dimension);
		//fullscreen
		driver.manage().window().fullscreen();
		//capture and print size
		System.out.println(driver.manage().window().getSize());

	}

}

package navigateMethodFromWebDriver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearn_getWindowHandleMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//create object for chrome browser
		WebDriver driver=new ChromeDriver();
		
		//capture session id
		String sessionID=driver.getWindowHandle();
		
		//printing statement
		System.out.println(sessionID);
	}

}
//o/p-970C1C423484A291A0023DE4485091CE
//	4F138400C59282C460D4F648D0DBDBB5
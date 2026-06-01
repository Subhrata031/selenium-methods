package Newselenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassWork2 {

    public static void main(String[] args) throws InterruptedException {

        // Launch Chrome browser
        WebDriver driver = new ChromeDriver();

        // Maximize browser
        driver.manage().window().maximize();
        Thread.sleep(2000);

        // Fullscreen browser
        driver.manage().window().fullscreen();
        Thread.sleep(2000);

        // Maximize again
        driver.manage().window().maximize();

        // Navigate to Amazon
        driver.get("https://www.amazon.in/");
        System.out.println(driver.getTitle());

        Thread.sleep(2000);

        // Close browser
        driver.quit();
    }
}

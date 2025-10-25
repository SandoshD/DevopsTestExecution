package devopsTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BasicTest {
	
	
	@Test
	public void testOne() {
        WebDriverManager.chromedriver().setup(); // Automatically downloads driver
        
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.google.com");
        System.out.println("Chrome Title: " + driver.getTitle());
        Assert.assertTrue(driver.getTitle().contains("Google"));
        
        driver.quit();
	}

}

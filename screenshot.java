package sruthy;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class screenshot {
	WebDriver driver;
	@Before
	public void before() {
		driver =new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/?m=1");
		
	}
	@Test
	public void testone() throws Exception {
		File scr=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(scr,new File("./screenshot/page.png"));
		
		WebElement bnt=driver.findElement(By.id("alertBtn"));
		File butten=bnt.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(butten, new File("./screenshot/button.png"));
		
		
	}
	
	

}

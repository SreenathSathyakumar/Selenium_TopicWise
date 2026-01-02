package Topics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class nestedIframe {

@Test
	public void frames() {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/nested_frames");
		
		driver.switchTo().frame("frame-top");
		driver.switchTo().frame("frame-left");
		String leftWord = driver.findElement(By.tagName("body")).getText();
		System.out.println(leftWord);
		
		driver.switchTo().parentFrame();
		driver.switchTo().frame("frame-right");
		String rightWord = driver.findElement(By.tagName("body")).getText();
		System.out.println(rightWord);
		
		driver.switchTo().defaultContent();
		driver.switchTo().frame("frame-bottom");
		String bottomWord = driver.findElement(By.tagName("body")).getText();
		System.out.println(bottomWord);



	}
}

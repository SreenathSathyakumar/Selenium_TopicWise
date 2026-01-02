package Topics;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class window_Handling {
@Test
	public void window_handle() {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/windows");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));
		driver.findElement(By.xpath("//a[text()='Click Here']")).click();
		String parentWindow = driver.getWindowHandle();
		Set<String> allWindow = driver.getWindowHandles();
		for(String singleWindow : allWindow) 
		{
			if(!singleWindow.equalsIgnoreCase(parentWindow)) {
				driver.switchTo().window(singleWindow);
				String childWindowText =	driver.findElement(By.tagName("h3")).getText();
				System.out.println(childWindowText);
			}
		}
		driver.quit();

	}
	
}

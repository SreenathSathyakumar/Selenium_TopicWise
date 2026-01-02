package Topics;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class mouseHovers {
	@Test
	public void househover() {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/hovers");
		driver.manage().window().maximize();
		Actions action = new Actions(driver);
		List<WebElement> figures = driver.findElements(By.className("figure"));
		action.moveToElement(figures.get(0)).build().perform();
		
		driver.findElement(By.xpath("(//a[text()='View profile'])[1]")).click();
		driver.quit();
	}


}

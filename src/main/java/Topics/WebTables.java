package Topics;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WebTables {
@Test
	public void webtabel() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/tables");
		
		List<WebElement> rows = driver.findElements(By.xpath("//table[@id=\"table1\"]/tbody/tr"));
		for(WebElement row : rows) {
			String lastNmae = row.findElement(By.xpath("td[1]")).getText();
			String firstNmae = row.findElement(By.xpath("td[2]")).getText();
			
			if(lastNmae.contains("Bach") && firstNmae.contains("Frank")) {
				String due = row.findElement(By.xpath("td[4]")).getText();
				System.out.println(due);
				Assert.assertEquals(due, "$51.00");
			}
		}
	}
}

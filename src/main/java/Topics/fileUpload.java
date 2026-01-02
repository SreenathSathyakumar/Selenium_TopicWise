package Topics;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class fileUpload {
	@Test
  public void uploadfile() {
	  WebDriver driver = new ChromeDriver();
	  driver.get("https://the-internet.herokuapp.com/upload");
	  
	  String filePath = System.getProperty("user.dir") + "/uploadTest.txt";
	  File f = new File(filePath);
	  try {
		f.createNewFile();
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	  
	  driver.findElement(By.id("file-upload")).sendKeys(filePath);
	  driver.findElement(By.id("file-submit")).click();
	  
	String fileuploaded =  driver.findElement(By.tagName("h3")).getText();
	  System.out.println(fileuploaded);
  }
}

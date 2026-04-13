package assesment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class parameter {
@Parameters({"a","b"})
@Test
public void param(String q, String w) throws InterruptedException {
	System.setProperty("webdriver.chrome.driver", "D:\\chromedriver.exe");
	ChromeDriver driver = new ChromeDriver();
	driver.get("https://www.mycontactform.com/");
	driver.manage().window().maximize();
	driver.findElement(By.xpath("/html/body/div[3]/div[2]/div[1]/form/fieldset/div[1]/input")).sendKeys(q);
	driver.findElement(By.xpath("/html/body/div[3]/div[2]/div[1]/form/fieldset/div[2]/input")).sendKeys(w);
	driver.findElement(By.xpath("/html/body/div[3]/div[2]/div[1]/form/div/input")).click();	
	Thread.sleep(2000);
	driver.manage().window().minimize();
	driver.close();

	
}



}

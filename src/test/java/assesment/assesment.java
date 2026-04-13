package assesment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class assesment {
	ChromeDriver driver;
	
	public void data() {
		System.setProperty("webdriver.chrome.driver", "D:\\chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.mycontactform.com/");
	}

	public void method() {
		driver.manage().window().maximize();
	}
	
	@Test
	public void testcase() {
		driver.findElement(By.xpath("/html/body/div[3]/div[2]/div[1]/form/fieldset/div[1]/input")).sendKeys("qwerty");
		driver.findElement(By.xpath("/html/body/div[3]/div[2]/div[1]/form/fieldset/div[2]/input")).sendKeys("1234");
		driver.findElement(By.xpath("/html/body/div[3]/div[2]/div[1]/form/div/input")).click();		
	}
	
		public void aftertest() throws InterruptedException {
		Thread.sleep(3000);
	}
	
	public void aftermethod() {
		driver.manage().window().minimize();
	}

	public void afteerclass() {
		driver.close();
	}
	

}

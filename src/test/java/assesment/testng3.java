package assesment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class testng3 {
ChromeDriver driver;
@BeforeClass
	public void one() {
System.setProperty("webdriver.chrome.driver", "D:\\chromedriver.exe");
ChromeDriver driver = new ChromeDriver();
driver.get("https://www.mycontactform.com/");
System.out.println("start");
	}
@BeforeMethod
	public void max() {
	driver.manage().window().maximize();
	}
@BeforeTest
	public void ref() throws InterruptedException {
	Thread.sleep(3000);
	}
@Test(priority =1)
	public void two() {
	driver.findElement(By.xpath("//*[@id=\"user\"]")).sendKeys("qwerty");
	}
@Test(priority =2)
	public void three() {
	driver.findElement(By.xpath("//*[@id=\"pass\"]")).sendKeys("1234");
	}
@Test(priority =3)
	public void four() {
	driver.findElement(By.xpath("//*[@id=\"right_col_top\"]/form/div/input")).click();
	}
@AfterTest
	public void five() throws InterruptedException {
	Thread.sleep(2000);
	System.out.println("stop");
	}
@AfterMethod
	public void close() {
	driver.close();
}
}

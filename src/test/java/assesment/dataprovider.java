package assesment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;

public class dataprovider {
@DataProvider(name ="qwe")
public static Object[][] name(){
	Object[][] name={
		{"qwe","123"},
		{"asd","456"},
		{"zxc","789"}
		};
	return name;
}
public void data(String username, String Password) throws InterruptedException {
	System.setProperty("webdriver.chrome.driver", "D:\\chromedriver.exe");
	ChromeDriver driver = new ChromeDriver();
	driver.get("https://www.mycontactform.com/");
	driver.manage().window().maximize();
	driver.findElement(By.xpath("/html/body/div[3]/div[2]/div[1]/form/fieldset/div[1]/input")).sendKeys(username);
	driver.findElement(By.xpath("/html/body/div[3]/div[2]/div[1]/form/fieldset/div[2]/input")).sendKeys(Password);
	driver.findElement(By.xpath("/html/body/div[3]/div[2]/div[1]/form/div/input")).click();	
	Thread.sleep(2000);
	driver.manage().window().minimize();
	driver.close();
}
}

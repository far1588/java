package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AirIndia {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://www.airindia.com/");
		Thread.sleep(2000);
		SearchContext shadow_host=driver.findElement(By.xpath("//div[@class='ai-search-categories']")).getShadowRoot();
		shadow_host.findElement(By.cssSelector("input[@name='dpFromDate']")).click();

	}

}

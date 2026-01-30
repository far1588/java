package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class goIbiboPopup {

	public static void main(String[] args) throws InterruptedException {
		String monthAndYear="August 2025";
		String date="28";
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();
		driver.get("https://www.goibibo.com/");
		driver.findElement(By.xpath("//span[@role='presentation']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[.='Departure']")).click();
		for(;;) {
			try {
				driver.findElement(By.xpath("//div[.='"+monthAndYear+"']/parent::div[@class=\"DayPicker-Month\"]/descendant::p[.='"+date+"']")).click();
				break;
			}catch (Exception e) {
				Thread.sleep(2000);
				driver.findElement(By.xpath("//span[@aria-label='Next Month']")).click();
			}
		}

	}

}

		

	

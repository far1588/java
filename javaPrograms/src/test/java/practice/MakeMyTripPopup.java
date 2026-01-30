package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MakeMyTripPopup {

	public static void main(String[] args) throws InterruptedException {
		String monthAndYear="August 2025";
		String date="28";
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.makemytrip.com/");
		driver.findElement(By.xpath("//span[@data-cy='closeModal']")).click();
		driver.findElement(By.xpath("//p[@data-cy='departureDate']")).click();
		for(;;) {
			try {
				driver.findElement(By.xpath("//div[.='"+monthAndYear+"']/parent::div[@class='DayPicker-Month']/descendant::p[.='"+date+"']")).click();
				break;
			}catch (Exception e) {
				Thread.sleep(2000);
				driver.findElement(By.xpath("//span[@aria-label='Next Month']")).click();
			}
		}

	}

}

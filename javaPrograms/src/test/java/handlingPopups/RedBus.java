package handlingPopups;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RedBus {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.redbus.in/");
		driver.findElement(By.xpath("//div[@class='srcDestWrapper___e67e69']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@class='listHeader___90a8b7' and text()='Bangalore']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[@class='listHeader___90a8b7' and text()='Coimbatore']")).click();

		driver.findElement(By.xpath("//span[text()='Date of Journey']")).click();
		for(;;) {
			try {
				driver.findElement(By.xpath("//div[@class=\"monthArea___282fb1\"]/descendant::p[@class=\"monthYear___2b924f\" and text()='June' and text()='2025']/ancestor::div[@class=\"monthArea___282fb1\"]/following-sibling::ul/descendant::span[text()='28']")).click();
				break;
			}
				
			 catch (Exception e) {
				driver.findElement(By.xpath("//i[@class='icon icon-arrow arrow___2dd861 right___841620 ']")).click();	
			 }	}
              driver.findElement(By.xpath("//button[@class='primaryButton___2f7bf2 searchButtonWrapper___90670b']")).click();
              driver.findElement(By.xpath("//div[text()='KSRTC (Kerala) - 83']/ancestor::div[@class='timeFareBoWrap___9488fe']/following-sibling::button")).click();
	        //  driver.switchTo().frame(0);
              List<WebElement> availableSeats = driver.findElements(By.xpath("//span[@class='seatPrice__ind-seat-styles-module-scss-CdBu1']"));
	         int seatCount = availableSeats.size();
	         System.out.println(seatCount);
	         for(int i=1;i<=seatCount-1;i++) {
	        	String text = availableSeats.get(i).getText();
	        	System.out.println(text);
	         }
	         Thread.sleep(2000);
	         driver.findElement(By.xpath("(//span[@class='seatPrice__ind-seat-styles-module-scss-CdBu1'])[position()=1]")).click();
	        WebElement save = driver.findElement(By.xpath("//button[@class='primaryButton___2f7bf2 button___2b7236']"));
	   String    savee= save.getText();
	   save.click();
	      System.out.println(savee);
	}

}

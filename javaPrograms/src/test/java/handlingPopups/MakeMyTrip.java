package handlingPopups;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class MakeMyTrip {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new EdgeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.makemytrip.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[@class='commonModal__close']")).click();
		Thread.sleep(2000);
        driver.findElement(By.xpath("//span[text()='Hotels']/parent::a[@class='headerIcons makeFlex hrtlCenter column']")).click();
        driver.findElement(By.xpath("//label[@for='city']")).click();
        driver.findElement(By.xpath("//div[@class='makeFlex paddingLR16 apendBottom5 typingTxtContainer']/parent::div[@id='react-autowhatever-1']/descendant::span[.='Delhi']")).click();
        driver.findElement(By.xpath("//div[text()='June' and contains(.,'2025')]/ancestor::div[@class='DayPicker-Month']/div[@class='DayPicker-Body']/div/div[text()='28']")).click();
        driver.findElement(By.xpath("//div[text()='June' and contains(.,'2025')]/ancestor::div[@class='DayPicker-Month']/div[@class='DayPicker-Body']/div/div[text()='29']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//div/p[text()='Room']/ancestor::div[@class=\"rmsGst__row\"]/div[@class=\"gstSlctCont\"]")).click();
        driver.findElement(By.xpath("//ul[@class='gstSlct__list']/li[text()='0' and text()='2']")).click();
        driver.findElement(By.xpath("//p[text()='Adults']/ancestor::div[@class='rmsGst__row']/descendant::div[@class='gstSlct']")).click();
        driver.findElement(By.xpath("//ul[@class='gstSlct__list']/li[text()='0' and text()='3']")).click();
        driver.findElement(By.xpath("//p[text()='Children']/ancestor::div[@class='rmsGst__row']/descendant::div[@class='gstSlct']")).click();
        driver.findElement(By.xpath("//ul[@class='gstSlct__list']/li[text()='0' and text()='0']")).click();
        driver.findElement(By.xpath("//button[text()='APPLY']")).click();
        driver.findElement(By.xpath("//button[@id='hsw_search_button']")).click();
        
	}

}

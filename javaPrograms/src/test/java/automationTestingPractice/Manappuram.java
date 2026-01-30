package automationTestingPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Manappuram {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.manappuram.com/");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[text()='Loan calculator']/parent::a")).click();
		Thread.sleep(3000);
	
		JavascriptExecutor jse=(JavascriptExecutor)driver;
		jse.executeScript("window.scrollBy(0,4000)");
		WebElement calHead = driver.findElement(By.xpath("//input[@name='username']"));
		Actions a=new Actions(driver);
		a.moveToElement(calHead).perform();
		
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("barnie");
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("abs@gmail.com");
		driver.findElement(By.xpath("//input[@name='city']")).sendKeys("chennai");
		driver.findElement(By.xpath("//input[@name='gold_weight']")).sendKeys("100");
		driver.findElement(By.xpath("//input[@name='phone_number']")).sendKeys("7894562512");
		driver.findElement(By.xpath("//input[@id='edit-amount-required']")).sendKeys("25000");
		driver.findElement(By.xpath("(//span[@class='select2-selection__arrow'])[position()=1]")).click();
		driver.findElement(By.xpath("//span[@class='select2-results']/ul/li[text()='Andaman and Nicobar Islands']")).click();
		driver.findElement(By.xpath("(//span[@class='select2-selection__arrow'])[position()=2]")).click();
		driver.findElement(By.xpath("//span[@class='select2-results']/ul/li[text()='With Stone']")).click();
		driver.findElement(By.id("edit-submit")).submit();
		
		JavascriptExecutor jse1=(JavascriptExecutor)driver;
		jse1.executeScript("window.scrollBy(0,4000)");
		WebElement calHead1 = driver.findElement(By.xpath("//input[@name='phone_number']"));
		Actions a1=new Actions(driver);
		a1.moveToElement(calHead1).perform();
		
		String actNum = "7894562512";
		driver.findElement(By.xpath("//input[@name='phone_number']")).sendKeys(actNum);
		int actLength = actNum.length();
		System.out.println(actLength);
		int expLength = 10;
		if(actLength==expLength) {
			System.out.println("pass");
		}else {
			System.out.println("fail");
		}
		
	}

}

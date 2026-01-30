package practice;

import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class TestAutomationPra {

	public static void main(String[] args) throws InterruptedException {

		
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(2000);
		JavascriptExecutor jse=(JavascriptExecutor)driver;
	jse.executeScript("window.scrollTo(0,1500)");
	WebElement src = driver.findElement(By.xpath("//p[text()='Drag me to my target']/parent::div"));
	WebElement dest = driver.findElement(By.xpath("//div[@id='droppable']"));
	Actions a =new Actions(driver);
	a.dragAndDrop(src, dest).perform();
	}

}

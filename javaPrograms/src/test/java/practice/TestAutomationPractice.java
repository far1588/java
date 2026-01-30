package practice;

import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class TestAutomationPractice {

	public static void main(String[] args) throws InterruptedException {

		Scanner s=new Scanner(System.in);
		System.out.println("Enter the product name");
		String productexpected = s.nextLine().trim();
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(2000);
		JavascriptExecutor jse=(JavascriptExecutor)driver;
		jse.executeScript("window.scrollTo(0,2200)");
	driver.findElement(By.xpath("//table[@id='taskTable']/tbody/tr/td[contains(.,"+"productexpected"+")]"));
	
	////table[@id='taskTable']/tbody/tr/td[contains(.,'Chrome')]/following-sibling::td/parent::tr/ancestor::table[@id="taskTable"]/child::thead/child::tr[@id="headers"]/child::th[4]
                                                       ////table[@id='taskTable']/descendant::td[text()='Chrome']/following-sibling::td[contains(text(),'Mbps')]
		WebElement data = driver.findElement(By.xpath("//table[@id='taskTable']/descendant::td[text()='"+productexpected+"']/following-sibling::td[contains(text(),'Mbps')]"));
			String mbps = data.getText();
			System.out.println(mbps);
	  
				}
	}



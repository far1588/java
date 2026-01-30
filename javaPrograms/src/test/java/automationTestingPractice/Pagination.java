package automationTestingPractice;

import java.time.Duration;
import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Pagination {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string");
		String item=sc.nextLine();
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com");
		
		
		Actions act = new Actions(driver);
		WebElement table = driver.findElement(By.id("productTable"));
		act.scrollToElement(table).perform();
		List<WebElement> paginationOp = driver.findElements(By.xpath("//ul[@class='pagination']/li/a[@href='#']"));
		int count = paginationOp.size();
		System.out.println(count);
		for(int i=1;i<=count-1;i++) {
			

			try {
				
			driver.findElement(By.xpath("//table[@id='productTable']/tbody/tr[contains(.,'"+item+"')]/td[4]")).click();
			String price =driver.findElement(By.xpath("//table[@id='productTable']/tbody/tr[contains(.,'"+item+"')]/td[3]")).getText();
			System.out.println(price);
			break;
			}
			catch (Exception e) {
				paginationOp.get(i).click();
			}
		}
		driver.quit();
	}
		


	}



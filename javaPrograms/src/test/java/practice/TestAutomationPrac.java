package practice;

import java.time.Duration;
import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class TestAutomationPrac {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the name");
		String actualPname = sc.nextLine();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com");
		Actions act = new Actions(driver);
		WebElement table = driver.findElement(By.id("productTable"));

		act.scrollToElement(table).perform();
	//	List<WebElement> name = driver.findElements(By.xpath(
	//			"//div[@class='table-container']/table/thead/tr/th[contains(text(),'Name')]/../../../tbody/tr/td"));
				WebElement productName = driver.findElement(By.xpath("//table[@id='productTable']/thead/tr/th[2]/../../../tbody/tr/td[contains(.,'Smartphone')]"));
			WebElement productnameSize = driver.findElement(By.xpath("//table[@id='productTable']/thead/tr/th[2]/../../../tbody/tr/td[2]"));
//		List<WebElement> price = driver.findElements(By.xpath("//div[@class='table-container']/table/thead/tr/th[contains(text(),'Price')]/../../../tbody/tr/td"));
//		int count = name.size();
//		System.out.println(count);
		List<WebElement> pages = driver.findElements(By.xpath("//ul[@class='pagination']/li/a[@href='#']"));
		int count1 = pages.size();
		System.out.println(count1);
//		for(WebElement page:pages) {
//		for (int i = 0; i <name.size(); i++) {
//			WebElement actualName = driver.findElement(By.xpath("//table[@id='productTable']/tbody/tr/td[contains(text(),'"+"actualPname"+"')]"));
//			page.click();
//			if (name.equals(actualName)){
//				driver.findElement(By.xpath("//td/input")).click();
//				
//				String price = driver.findElement(By.xpath("//div[@class='table-container']/table/thead/tr/th[contains(text(),'Price')]/../../../tbody/tr/td"))
//						.getText();
//				
//				System.out.println(price);
//				break;
			}}}}}

	



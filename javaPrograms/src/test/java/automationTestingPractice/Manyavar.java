package automationTestingPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Manyavar {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.manyavar.com/");
		driver.findElement(By.xpath("//button[@class='decline btn btn-primary']")).click();
		List<WebElement> homeFea = driver.findElements(By.xpath("//li[@class='nav-head-highlight nav-item dropdown hidden-md-down']"));
		int count = homeFea.size();
		for(int i=0;i<count;i++) {
		String	homeF=homeFea.get(i).getText();
		System.out.println(homeF);
		}
//		Thread.sleep(1000);
//		WebElement calHead1 = driver.findElement(By.xpath("//h3[@class='social-heading']"));
//		Actions a1=new Actions(driver);
//		a1.moveToElement(calHead1).perform();
		//window.scrollTo(0,document.body.scrollHeight);
//		JavascriptExecutor jse=(JavascriptExecutor)driver;
//		jse.executeScript("window.scrollTo(0,1200)");

		List<WebElement> socials= driver.findElements(By.xpath("//ul[@class='social']/li/a"));
		int countS = socials.size();
		System.out.println(countS+"---count---");
		for(int i=0;i<countS;i++) {
		String	slink=socials.get(i).getText();
//		for(WebElement social:socials) {
//		String slink = social.getText();
		System.out.println(slink);
		}
	}

}

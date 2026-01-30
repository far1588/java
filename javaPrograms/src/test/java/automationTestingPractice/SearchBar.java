package automationTestingPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SearchBar {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.findElement(By.xpath("//input[@id='Wikipedia1_wikipedia-search-input']")).sendKeys("hi");
		
		
		//click on search button
		driver.findElement(By.xpath("//input[@class=\"wikipedia-search-button\"]")).click();
		
		// check if W symbol is displayed or not
		boolean symbol = driver.findElement(By.xpath("//img[@src='https://resources.blogblog.com/img/widgets/icon_wikipedia_w.png']")).isDisplayed();
		if(symbol==true) {
			System.out.println("is displayed");
		}
			else {
				System.out.println("not displayed");
		}
		//driver.quit();
	}

}

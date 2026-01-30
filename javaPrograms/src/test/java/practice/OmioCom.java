package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OmioCom {

	public static void main(String[] args) {
	
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.omio.com/");
		WebElement fromtxt = driver.findElement(By.xpath("//input[@data-id=\"departurePosition\"]/parent::div/descendant::div[@class=\"_37b18\"]/descendant::p[@class=\"sc-g3hesy-7 GnJvZ\" and contains(.,'Bangalore')]"));
        fromtxt.sendKeys("Bangalore");
        fromtxt.submit();
	}

}

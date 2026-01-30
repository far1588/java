package ey;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinks {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.onlinesbi.sbi/");
		List<WebElement> Alllinks = driver.findElements(By.xpath("//a"));
		System.out.println(Alllinks);
		for(WebElement link:Alllinks) {
		
			String eachlink = link.getAttribute("href");
			try {
				URL url=new URL(eachlink);
				HttpURLConnection httpconn=(HttpURLConnection)url.openConnection();
				int statuscode=httpconn.getResponseCode();
				if(statuscode>=400) {
					System.out.println(eachlink+" "+statuscode);
				}
			}catch (Exception e) {
				System.out.println("no broken links");
			}
		}
		driver.quit();
	}

}

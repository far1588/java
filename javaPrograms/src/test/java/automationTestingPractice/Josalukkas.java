package automationTestingPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Josalukkas {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.joyalukkas.in/");
		driver.findElement(By.xpath("//div[@class='close_action']")).click();
		JavascriptExecutor jse=(JavascriptExecutor)driver;
		jse.executeScript("window.scrollTo(0,7850)");
		
		 List<WebElement> socials = driver.findElements(By.xpath("//ul[@class='social_links']"));
		 int count = socials.size();
		
		for(int i=0;i<count;i++) {
			 String social = socials.get(i).getText();
			 System.out.println(social);
			 
	    boolean fb = driver.findElement(By.xpath("//a[@href='https://www.facebook.com/Joyalukkas']")).isDisplayed();
	    if(fb==true) {
	    	System.out.println("fb icon is displayed");
	    }else {
	    	System.out.println("fb icon is not displayed");
	    }
	    boolean insta = driver.findElement(By.xpath("//a[@href='https://www.instagram.com/joyalukkas/']")).isDisplayed();
	    if(insta==true) {
	    	System.out.println("insta icon is displayed");
	    }else {
	    	System.out.println("insta icon is not displayed");
	    }
	    boolean twit = driver.findElement(By.xpath("//a[@href='https://twitter.com/Joyalukkas']")).isDisplayed();
	    if(twit==true) {
	    	System.out.println("twit icon is displayed");
	    }else {
	    	System.out.println("twit icon is not displayed");
	    }
		 }
     
	}

}

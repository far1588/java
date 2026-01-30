package handlingPopups;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Kushals {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String actcareer="Careers";
		String actAboutus="About Us";
		String actBlogs="Blogs";
		String actHappyCustomers="Happy Customers";
		driver.get("https://www.kushals.com/");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[@id='wzrk-cancel']")).click();
    	  String expcareer = driver.findElement(By.xpath("//a[@class='no-wrap' and text()='Careers']")).getText();
    	 // System.out.println(expcareer);
    	   if(actcareer.equals(expcareer)) {
    		   System.out.println(actcareer+" ---pass");
    	   }else {
    		   System.out.println("fail");
    	   }
    	   String expAboutus = driver.findElement(By.xpath("//a[@class='no-wrap' and text()='About Us']")).getText();
    	   if(actAboutus.equals(expAboutus)) {
    		   System.out.println(actAboutus+" ---pass");
    	   }else {
    		   System.out.println("fail");
    	   }
    	   String expBlogs = driver.findElement(By.xpath("//a[@class='no-wrap' and text()='Blogs']")).getText();
    	   if(actBlogs.equals(expBlogs)) {
    		   System.out.println(actBlogs+" ---pass");
    	   }else {
    		   System.out.println("fail");
    	   }
    	   String expHappyCustomers = driver.findElement(By.xpath("//a[@class='no-wrap' and text()='Happy Customers']")).getText();
    	   if(actHappyCustomers.equals(expHappyCustomers)) {
    		   System.out.println(actHappyCustomers+" ---pass");
    	   }else {
    		   System.out.println("fail");
    	   }
    	   
    	   
    	   
    	   
       }
        }
	



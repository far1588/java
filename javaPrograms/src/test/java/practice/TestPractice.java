package practice;

import java.time.Duration;
import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class TestPractice {

	public static void main(String[] args) throws InterruptedException {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the name");
		String actualPname = sc.nextLine();
		WebDriver driver = new ChromeDriver();
		//driver.manage().window().maximize();
	//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com");
		Actions act = new Actions(driver);
		WebElement table = driver.findElement(By.id("productTable"));

		act.scrollToElement(table).perform();
             boolean flag=false;
			List<WebElement> productName = driver.findElements(By.xpath("//table[@id='productTable']/tbody/tr/td[2]"));
			//WebElement productnameSize = driver.findElement(By.xpath("//table[@id='productTable']/thead/tr/th[2]/../../../tbody/tr/td[2]"));
		    int productNamesize = productName.size();
		    System.out.println(productNamesize);
          for(WebElement prodname:productName) {
        	 // for(int i=0;i<productNamesize;i++) {
        	  while(flag==false){
        	 String prodlist = prodname.getText();
        	 System.out.println(prodlist);
        	 Thread.sleep(2000);
        	WebElement chechbox = driver.findElement(By.xpath("//table[@id='productTable']/tbody/tr/td[text()='"+actualPname+"']/../td/input"));
        	 chechbox.click();
//        	 WebElement price = driver.findElement(By.xpath("//table[@id='productTable']/tbody/tr/td[text()='"+actualPname+"']/../td[3]"));
//        	 String productprice = price.getText();
//        	 System.out.println(productprice);
//        	 flag=true;
//        	// if(productNamesize==4) {
//        	WebElement page = driver.findElement(By.xpath("//ul[@class='pagination']/li/a[@href='#']"));
        	 }
          }
          
          
	}

}

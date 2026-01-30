package automationTestingPractice;

import java.io.File;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class NameAddressAndTextBox {

	public static void main(String[] args) throws InterruptedException {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter day of a week");
      String  day=sc.nextLine();
      System.out.println("Enter country: usa,canada,uk,germany");
      String  country=sc.nextLine();
      System.out.println("Enter colour: red,green,blue,yellow");
      String  col=sc.nextLine();
      System.out.println("Enter animal: cat,cheetah,dog,deer");
      String  anim=sc.nextLine();
//      System.out.println("Enter month");
//      String month=sc.nextLine();
      String year="2025";
      String date="28";
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.findElement(By.id("name")).sendKeys("SweetiePie");
		driver.findElement(By.id("email")).sendKeys("SweetiePie@gmail.com");
		driver.findElement(By.id("phone")).sendKeys("5855555555");
		driver.findElement(By.id("textarea")).sendKeys("my name is sweetie pie");
		driver.findElement(By.id("female")).click();
		driver.findElement(By.id(""+day+"")).click();
		 WebElement sel = driver.findElement(By.id("country"));
		Select s=new Select(sel);
		Thread.sleep(2000);
		s.selectByValue(""+country+"");
		
		WebElement colour = driver.findElement(By.id("colors"));
		Select s1=new Select(colour);
		s1.selectByValue(""+col+"");
		
		WebElement animal = driver.findElement(By.id("animals"));
		Select s2=new Select(animal);
		s2.selectByValue(""+anim+"");
		
//		driver.findElement(By.id("datepicker")).click();
//		driver.findElement(By.xpath("//div[@class='ui-datepicker-title' and contains(.,'"+month+"') and contains(.,'"+year+"')]")).click();
//		
//		WebElement monthsel = driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));
//		
//		Select s=new Select(monthsel);
//		s.selectByVisibleText("Jul");
//		driver.findElement(By.xpath("//table[@class='ui-datepicker-calendar']/tbody/tr[3]/td/a[contains(.,"+date+")]")).click();
//
//		driver.findElement(By.id("start-date")).click();
//		
		//upload file
	String file=	"‪C:\\Users\\DELL\\Desktop\\upload.docx";
		driver.findElement(By.id("singleFileInput"))
	}

}

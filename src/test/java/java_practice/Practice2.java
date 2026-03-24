package java_practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Practice2 {

	public static void main(String[] args) {
		
		 WebDriverManager.chromedriver().setup();
	        WebDriver driver = new ChromeDriver();
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20)); // Increased wait time

	        driver.get("https://opensource-demo.orangehrmlive.com");
	        
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//p[text()='Username : Admin']")));
	        
	        WebElement Username = driver.findElement(By.xpath("//p[text()='Username : Admin']"));
	        
	        String a=Username.getText();
	        
	        System.out.println(a);
	        
	        String[]c=a.split(" ");
	        
	        System.out.println(c);
	        
	        String e="";
	        String f="";
	        
	        
	        
	        
	        WebElement Password = driver.findElement(By.xpath("//p[text()='Password : admin123']"));
	        
	        String b=Password.getText();
	        System.out.println(b);
	        
	        String[]d=b.split(" ");
	        System.out.println(d);
	        
	        for(int i=0;i<=c.length;i++) {
	        	
	        	e=e+c[2];
	        	break;
	        	
	        }
	        
	        System.out.println(e);
	        
	        for(int j=0;j<=d.length;j++) {
	        	
	        	f=f+d[2];
	        	break;
	        	
	        }
	        
	        System.out.println(f);
	        
	        driver.findElement(By.xpath("//input[@name='username']")).sendKeys(e);
	        driver.findElement(By.xpath("//input[@name='password']")).sendKeys(f);
	        driver.findElement(By.xpath("//button[@type='submit']")).click();
	        
	        
	        
	        
		
		
	}

}

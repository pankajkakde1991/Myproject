package java_practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Practice4 {

	public static void main(String[] args) {
		
		 WebDriverManager.chromedriver().setup();
	        WebDriver driver = new ChromeDriver();
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20)); // Increased wait time

	        driver.get("https://opensource-demo.orangehrmlive.com");
	        
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//p[text()='Username : Admin']")));
	        
	        WebElement Username = driver.findElement(By.xpath("//p[text()='Username : Admin']"));
	        
	        String a=Username.getText();
	        
	        String c=a.substring(11,16);
	        
	        System.out.println(c);
	        
	        
	        WebElement Password = driver.findElement(By.xpath("//p[text()='Password : admin123']"));
	        
	        String b=Password.getText();
	        
	        String d=b.substring(11,19);
	        
	        System.out.println(d);
	        
	       
	        
	        driver.findElement(By.xpath("//input[@name='username']")).sendKeys(c);
	        driver.findElement(By.xpath("//input[@name='password']")).sendKeys(d);
	        driver.findElement(By.xpath("//button[@type='submit']")).click();
	        
	        List<WebElement>element=driver.findElements(By.tagName("a"));
			for(WebElement url:element) {
				System.out.println(url.getSize());
			
//	        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//			driver.manage().window().maximize();  
//	        String c="Admin";
//	        String d="admin123";
//	driver.findElement(By.xpath("//*[@name=\"username\"]")).sendKeys(c);
//    driver.findElement(By.xpath("//*[@name=\"password\"]")).sendKeys(d);
//    driver.findElement(By.xpath("//*[@type=\"submit\"]"));
	        
		
	
	}}}



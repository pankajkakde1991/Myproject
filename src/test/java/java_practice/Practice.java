package java_practice;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Practice {
	




public static void newWindow(WebDriver driver, String parentwindow) {
		
		Set<String> handle=driver.getWindowHandles();
		Iterator<String> itr=handle.iterator();
		while(itr.hasNext()) {
			String childwindow=itr.next();
			
			if(!childwindow.equals(parentwindow)) {
				
				driver.switchTo().window(childwindow);
				
				break;
				
			}
		}
	}
	

	
	public static void main(String[] args) throws AWTException, InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		
		driver.get("https://nichethyself.com/tourism/home.html");
		WebElement aa = driver.findElement(By.xpath("//a[text()='Customized tours']"));
		aa.click();
		
		String parentwindow=driver.getWindowHandle();
		
		
		
		Practice.newWindow(driver, parentwindow);
		
		
		WebElement drpdwn = driver.findElement(By.id("days"));
		
		Select select=new Select(drpdwn);
		
		select.selectByVisibleText("Home Stay");
		
		driver.findElement(By.xpath("//label[text()='England']/input")).click();
		driver.findElement(By.xpath("//button[text()='Contact us!']")).click();
		
		driver.close();
		driver.switchTo().window(parentwindow);
		
		Practice.newWindow(driver, parentwindow);
		
		
		
		driver.findElement(By.xpath("//span[@class='glyphicon glyphicon-search']")).click();
		
		
		wait.until(ExpectedConditions.alertIsPresent());
		
		Alert alert=driver.switchTo().alert();
		
		Thread.sleep(1000);
		
		alert.sendKeys("London");
		
		alert.accept();
		
		driver.close();
//		
//		
//		Thread.sleep(1000);
		
//		Robot robot=new Robot();
//		robot.keyPress(KeyEvent.VK_L);
//		robot.keyRelease(KeyEvent.VK_L);
		
//		Actions  action=new Actions(driver);
//		
//		Thread.sleep(1000);
//		
//		action.sendKeys("London").build().perform();
		
		
		
		
		
		
		driver.switchTo().window(parentwindow);
		
		aa.click();
		Practice.newWindow(driver, parentwindow);
		
		driver.findElement(By.xpath("//button[text()='Submit']")).click();
		
		Thread.sleep(1000);
		
		driver.quit();
		
		

	}
	

}

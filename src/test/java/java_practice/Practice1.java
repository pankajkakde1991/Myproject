package java_practice;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Practice1 {

	public static void main(String[] args) throws IOException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.google.com/");
		
		driver.findElement(By.name("q")).sendKeys("pankaj");
		
		
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@data-view-type='1']")));
		
		List<WebElement> elements=driver.findElements(By.xpath("//*[@data-view-type='1']"));
		
		for(WebElement element:elements) {
			System.out.println(element.getText());
			
			
		}
		
		WebElement first=elements.get(4);
		first.click();
		
		
//		if(!elements.isEmpty()) {
//			WebElement first=elements.get(2);
//					
//					first.click();
//			
//		}
		
		
		
		File screenshot=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(screenshot, new File(".//screenshot/screen1.png"));
		
		
		
		
		FileInputStream fs=new FileInputStream(".//excel/test.xlsx");
		XSSFWorkbook workbook=new XSSFWorkbook(fs);
		XSSFSheet sheet=workbook.getSheetAt(0);
		
		XSSFRow row=sheet.getRow(0);
		
		XSSFCell cell=row.getCell(0);
		
//		int rows=sheet.getLastRowNum();
//		int cols=sheet.getRow(1).getLastCellNum();
//		
//		
//		
//		
//		
//		for(int r=0;r<=rows;r++) {
//			
//			XSSFRow row=sheet.getRow(r);
//			
//			
//			
//			for(int c=0;c<=cols;c++) {
//				XSSFCell cell=row.getCell(c);
//				
//				
//				
//				
//				}
//				
//			}
		
		System.out.println(sheet.getRow(0).getCell(0)+" "+sheet.getRow(0).getCell(1));
		
		
		
	}
		

	}



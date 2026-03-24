package java_practice;

import java.time.Duration;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Assignment {
    

    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20)); // Increased wait time

        driver.get("https://opensource-demo.orangehrmlive.com");

        // Login
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='username']")));
        driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        // Navigate to Admin section
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Admin']")));
        driver.findElement(By.xpath("//span[text()='Admin']")).click();

        // Wait for and locate the pencil icons
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//i[@class='oxd-icon bi-pencil-fill']")));
        List<WebElement> elements = driver.findElements(By.xpath("//i[@class='oxd-icon bi-pencil-fill']"));

      

        // Edit the third user's role
        WebElement edit = elements.get(2);
        edit.click();

        // Wait for the role dropdown to be clickable
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='oxd-select-text--after']")));
        WebElement current_user_role_element = driver.findElement(By.xpath("//div[@class='oxd-select-text--after']"));
        current_user_role_element.click(); // Click to open the dropdown

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='listbox']//div[contains(@class, 'selected')]")));
        WebElement selected_role_element = driver.findElement(By.xpath("//div[@role='listbox']//div[contains(@class, 'selected')]"));
        String current_role = selected_role_element.getText();
       

        // Change the role
        if (current_role.equals("Admin")) {
            WebElement essOption = driver.findElement(By.xpath("//div[@role='listbox']//span[text()='ESS']"));
            essOption.click();
        } else if (current_role.equals("ESS")) {
            WebElement adminOption = driver.findElement(By.xpath("//div[@role='listbox']//span[text()='Admin']"));
            adminOption.click();
        }

        // Save the changes
        WebElement saveButton = driver.findElement(By.xpath("//button[@type='submit']"));
        saveButton.click();

        // Reopen the edit form for the same user to validate the change
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//i[@class='oxd-icon bi-pencil-fill']")));
        elements = driver.findElements(By.xpath("//i[@class='oxd-icon bi-pencil-fill']"));
        
        edit = elements.get(2);
        edit.click();

        // Wait for the role dropdown to be clickable
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='oxd-select-text--after']")));
        selected_role_element = driver.findElement(By.xpath("//div[@class='oxd-select-text--after']"));
        selected_role_element.click(); // Click to open the dropdown

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='listbox']//div[contains(@class, 'selected')]")));
        WebElement updated_role_element = driver.findElement(By.xpath("//div[@role='listbox']//div[contains(@class, 'selected')]"));
        String updated_role = updated_role_element.getText();
        
      

        // Validate the updated role
        if (current_role.equals("Admin")) {
            Assert.assertEquals(updated_role, "ESS", "Role update failed. Expected ESS but found " + updated_role);
        } else if (current_role.equals("ESS")) {
            Assert.assertEquals(updated_role, "Admin", "Role update failed. Expected Admin but found " + updated_role);
        }
        System.out.println("Role updated successfully to: " + updated_role);

        driver.quit(); // Ensure the browser is closed
    }
}

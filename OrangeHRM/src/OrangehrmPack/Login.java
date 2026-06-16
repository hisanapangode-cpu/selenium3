package OrangehrmPack;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Login extends BaseCode {
 public static WebDriverWait wait;
 @Test
 public void LoginTest() throws InterruptedException
 {
 wait=new WebDriverWait(driver,Duration.ofSeconds(30));
 
 Thread.sleep(2000);
 
 wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username"))).sendKeys("Admin");
 
 wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password"))).sendKeys("admin123");
 
 wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button"))).click();
 
 //validating login successfull or not
 
 wait.until(ExpectedConditions.urlToBe("https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index"));
 
 //validating title
 
 System.out.println("Logged in successfully");
 
 String title=driver.getTitle();
 
 System.out.println(title);
 
 Assert.assertEquals(title,"OrangeHRM", "Test failed because Title is different");
 
 //Assert.assertTrue(title.contains("OrangeHRM"), "Test failed because title doesn't contain OrangeHRM");

 }
	

}



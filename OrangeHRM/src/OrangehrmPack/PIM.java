package OrangehrmPack;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PIM extends Login {
 WebDriverWait wait;
 @Test
 public void TestPim()
 {
  
  wait=new WebDriverWait(driver,Duration.ofSeconds(20));
  
  //click on PIM button
  
  wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[2]/a"))).click();
  
  //verify PIM button is clicked
  
  wait.until(ExpectedConditions.urlContains("pim"));
  
  //verify title of PIM page
  
  String PIMtitle=driver.getTitle();
  
  System.out.println(PIMtitle);
 
//  Assert.assertEquals(PIMtitle, "OrangeHRM","Test failed because title is different");
  
  //Assert.assertTrue(atitle.contains("OrangeHRM"), "Test failed because title doesn't contain OrangeHRM");

  //click on Add button
  
 // wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Add Employee"))).click();
  
  WebElement AddButton=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[1]/button")));
  AddButton.click();
  
  //filling details
  //enter first name
  wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstName"))).sendKeys("Hisana");
  
  //enter middle name
  wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("middleName"))).sendKeys("Bint");
 
//enter last name
  wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("lastName"))).sendKeys("AbdulVahid");
 
  WebElement empID=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[1]/div[2]/div/div/div[2]/input")));
 
//verifying employee id
  
  //wait.until(ExpectedConditions.urlContains("addEmployee"));
  
  //get employee id
  String empid=empID.getAttribute("value");
 
  System.out.println("Employee ID:"+empid);
 
//clicks save button
  wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[2]/button[2]"))).click();
 
  System.out.println("Successfully added employee");
  
  
  
  
  
 }

}



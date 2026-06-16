package OrangehrmPack;


	import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
	import org.testng.annotations.AfterSuite;
	import org.testng.annotations.BeforeTest;
	
	public class BaseCode {

	
	 public static WebDriver driver;
	 @BeforeTest
	 public void launch() throws InterruptedException
	 {
	  System.out.println("Launching browser...");
	  driver=new ChromeDriver();
	  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index");
	  driver.manage().window().maximize();
	  Thread.sleep(5000); 
	 }
		
	   @AfterSuite
	   public void close() {
	   System.out.println("Closing browser..."); 
	   driver.close(); 
	   }
	   


	}



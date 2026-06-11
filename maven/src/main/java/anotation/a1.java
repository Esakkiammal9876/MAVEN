package anotation;




import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class a1 {
	
    /*before test:run only once before all the testcases started its execution
	after test:run only once after all the testcases finished its execution
	
	before class:run only once after before test
	after class:run only once before after test
	
	before method:run before each test case
	after method:run after each test case
	
	before test:entering
	before class:max
	     before method:ref
	        @test:content(test case)
	     after method:deleting
	after class:gettingurl
	after test:closing*/
	ChromeDriver obj;
	@BeforeTest
	public void entering() {
		
	      System.setProperty("webdriver.chrome.driver","C:\\Users\\maash\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe" );
          obj=new ChromeDriver();
          obj.get("https://www.google.co.in/");
	}
	@BeforeClass
	public void max() {
          obj.manage().window().maximize();
	}
	@BeforeMethod
	public void ref()
	{
          obj.navigate().refresh();
	}
	@Test
	public void testcase() {
          obj.findElement(By.xpath("/html/body/div[1]/div[1]/div/div/header/div[1]/div[2]/a")).click();
          obj.navigate().back();
	}
	@Test
	public void back() {
		obj.findElement(By.xpath("/html/body/div[1]/div[3]/form/div[1]/div[1]/div[1]/div[1]/div[2]/textarea")).sendKeys("Flower");
      	
	}
	@AfterMethod
	public void deleting() {
	
      	obj.manage().deleteAllCookies();
	}
	@AfterClass
	public void gettingurl() {
      	System.out.println(obj.getCurrentUrl());
	}
	@AfterTest
	public void closing() {
      	obj.close();
	}
	
    
}

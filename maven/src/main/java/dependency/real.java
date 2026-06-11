package dependency;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class real {
	ChromeDriver obj;
	@Test(priority=0,description="Google",groups="G1")
	public void window()
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\maash\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe" );
        obj=new ChromeDriver();
        obj.get("https://www.google.co.in/");
	}
	@Test(priority=1,groups="G1")
	public void max()
	{
		obj.manage().window().maximize();
	}
	@Test(priority=2,groups="G1")
	public void image()
	{
		obj.findElement(By.xpath("/html/body/div[1]/div[1]/div/div/header/div[1]/div[2]/a")).click();
	}
	@Test(priority=4,groups="G2")
	public void ref()
	{
		obj.navigate().refresh();
	}
	@Test(priority=3,dependsOnGroups="G1")
	public void back()
	{
		obj.navigate().back();
	}
	@Test(priority=5,dependsOnGroups="G2")
	public void close()
	{
		obj.quit();
	}
	
	

}

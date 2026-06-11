package dependency;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class dependsongroups {
	ChromeDriver obj;
	@Test(priority=0,groups="Textbox1")
	public void text1()
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\maash\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe" );
        obj=new ChromeDriver();
        obj.get("https://leafground.com/input.xhtml");
        obj.findElement(By.id("j_idt88:name")).sendKeys("Aashika.M");
        WebElement ans=obj.findElement(By.id("j_idt88:j_idt91"));
        ans.sendKeys(" follow");
        obj.quit();
	}
	@Test(priority=1,groups="Textbox1")
	public void text2()
	{
		WebElement res=obj.findElement(By.id("j_idt88:j_idt93"));
	       System.out.println(res.isEnabled());
	       WebElement val=obj.findElement(By.id("j_idt88:j_idt95"));
	       val.clear();
	       String val1=obj.findElement(By.id("j_idt88:j_idt97")).getAttribute("value");
	       System.out.println(val1);
	       obj.quit();
	}
	@Test(priority=2,groups="Textbox2",dependsOnGroups="Textbox1")
	public void text3()
	{
		 obj.findElement(By.id("j_idt88:j_idt99")).sendKeys("aashi@gmail.com");
	       obj.findElement(By.id("j_idt88:j_idt99")).sendKeys(Keys.TAB);
	       obj.findElement(By.id("j_idt106:thisform:age")).sendKeys(Keys.ENTER);
	       obj.findElement(By.id("j_idt106:float-input")).click();
	       obj.quit();
		
	}

}

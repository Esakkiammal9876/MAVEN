package attributes;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class a1 {
	
	/*testng:test next generation
	
	*testing framework
	*inspired from junit
	*annotations
	*assertions
	*waits
	*suite
	*parallel execution
	*automatic report generation
	
	*test case
	*   nonstatic
	*   @Test
	*   default order:alphabetical*/
	
	//priority
	//description
	//groups
	//invocation count
	//enable=false:disabling/ignoring
	ChromeDriver obj;
	@Test(priority=0,description="Grid 1",groups="Grid",invocationCount=1,enabled=true)
	public void g1() {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\maash\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe" );
        obj=new ChromeDriver();
        obj.get("https://leafground.com/grid.xhtml");
        obj.findElement(By.id("form:dt-products_head_checkbox")).click();
        obj.quit();
        
        
		
	}
	@Test(priority=1,description="Grid 2",groups="Grid",invocationCount=1,timeOut=7000,enabled=true)
    public void g2() throws InterruptedException {
		obj.findElement(By.id("form:dt-products:j_idt101")).click();
		Thread.sleep(2000);
		
		obj.findElement(By.xpath("/html/body/div[1]/div[5]/div[2]/form/div/div/div/div[2]/div[2]/table/thead/tr/th[5]")).click();
		Thread.sleep(2000);
		obj.findElement(By.id("form:dt-products:j_idt107")).click();
		Thread.sleep(2000);
		obj.findElement(By.id("form:dt-products:j_idt109")).click();
		obj.quit();
	}
	@Test(priority=2,description="Grid 3",groups="Grid",invocationCount=1,enabled=true)
	public void g3() throws InterruptedException {
		obj.findElement(By.xpath("/html/body/div[1]/div[5]/div[2]/form/div/div/div/div[2]/div[3]/span/a[1]")).click();
		Thread.sleep(2000);
		obj.findElement(By.xpath("/html/body/div[1]/div[5]/div[2]/form/div/div/div/div[2]/div[3]/span/a[2]")).click();
		Thread.sleep(2000);
		obj.findElement(By.xpath("/html/body/div[1]/div[5]/div[2]/form/div/div/div/div[2]/div[3]/span/a[3]")).click();
		Thread.sleep(2000);
		obj.findElement(By.xpath("/html/body/div[1]/div[5]/div[2]/form/div/div/div/div[2]/div[3]/span/a[4]")).click();
		Thread.sleep(2000);
		obj.findElement(By.xpath("/html/body/div[1]/div[5]/div[2]/form/div/div/div/div[2]/div[3]/span/a[5]")).click();
		Thread.sleep(2000);
		obj.findElement(By.xpath("/html/body/div[1]/div[5]/div[2]/form/div/div/div/div[2]/div[3]/span/a[6]")).click();
		obj.quit();
	}
	
		
		
	

}

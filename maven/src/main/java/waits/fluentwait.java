package waits;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.annotations.Test;

public class fluentwait {
	//fluent wait in selenium marks the maximum amount of time for selenium webdriver
	
	//to wait for a certain condition(web element) becomes visible.
	//It also defines how frequently webdriver will check if the condition appears
	//before throwing the"ElementNotVisibleException".
	
	@Test
	public void ab()
	{
		System.setProperty("webdriver.chrome.driver","C:\\Users\\maash\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe" );
        ChromeDriver obj=new ChromeDriver();
        obj.get("https://www.google.co.in/");
        //declare and initialize a fluent wait
               FluentWait w=new FluentWait(obj);
               //specify the timeout of the wait
               w.withTimeout(Duration.ofSeconds(4));
               
               
               w.withMessage("admin");
               
               //specify polling time
               //w.pollingEvery(2000,TimeUnit.MILLISECONDS);
               
              w.until(ExpectedConditions.alertIsPresent());
              obj.quit();
               
	}

}

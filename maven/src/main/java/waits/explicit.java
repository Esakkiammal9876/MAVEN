package waits;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class explicit {
/*	*Explicit wait:conditional synchronization
	
	*timelimit is applicable for particular conditions
	*Create an object for webdriver wait
	*pass driver object and timelimit
	*call untill method
	*call condition
	
	*code is correct:code is correct, if it executes within time limit,then it will proceed further
    *code is wrong:it will wait for the completion of timelimit,then it will throw up error*/
	
	@Test
	public void exp() {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\maash\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe" );
        ChromeDriver obj=new ChromeDriver();
        obj.get("https://www.google.co.in/");
        WebDriverWait w1=new WebDriverWait(obj,Duration.ofSeconds(10));
        w1.until(ExpectedConditions.titleIs("Google"));
        w1.until(ExpectedConditions.titleContains("og"));
        //w1.until(ExpectedConditions.alertIsPresent());
        //w1.until(ExpectedConditions.invisibilityOfElementLocated(By.linkText("Images")));
        w1.until(ExpectedConditions.elementToBeClickable(By.linkText("About")));
        obj.quit();
	}

}

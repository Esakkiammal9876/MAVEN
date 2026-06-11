package waits;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class implicit {
     /* *conditional waits  :explicit wait
        *unconditional waits  :implicit wait
        
        *implicit wait: once it is declared all the  code which is present after it will take the time limit
        
        *code is correct:code os correct,if it executes within time limit,then it will proceed further
        *code is wrong:it will wait for the completion of timelimit,then it will throw up error*/
	
	@Test
	public void imp() {
		 System.setProperty("webdriver.chrome.driver","C:\\Users\\maash\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe" );
         ChromeDriver obj=new ChromeDriver();
         obj.get("https://www.google.co.in/");
         obj.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
         obj.navigate().refresh();
         System.out.println(obj.getTitle());
         System.out.println(obj.getCurrentUrl());
         obj.findElement(By.linkText("Imagees")).click();
         obj.quit();
	}
}

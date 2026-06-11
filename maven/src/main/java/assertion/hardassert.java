package assertion;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(Listener.l1.class)
/*assertion: technique where we will comparing actual result with obtained result
1.hard assert
      provided by assert builtin class
      static in nature
      if assertion fails, it will not proceed further
      
 2.soft assert
      provided by assert builtin class
      nonstatic in nature
      if assertion fails,it will proceed further
      know the failure:invoke assertAll()

     * assertEquals(actual,expected)
     * assertNotEquals(actual,expected)
     * assertTrue(condition)
     * assertFalse(condition)*/

public class hardassert {
	@Test
	public void hard() {
		 System.setProperty("webdriver.chrome.driver","C:\\Users\\maash\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe" );
         ChromeDriver obj=new ChromeDriver();
         obj.get("https://demo.automationtesting.in/Register.html");
         Assert.assertEquals(obj.getTitle(),"Register");
         Assert.assertNotEquals(obj.getTitle(), "automation");
         WebElement ele=obj.findElement(By.linkText("WebTable"));
         Assert.assertTrue(ele.isDisplayed());
         Assert.assertFalse(ele.isSelected());
         obj.quit();
	}
	
	

}

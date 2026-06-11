package assertion;

import org.openqa.selenium.By;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class soft {
	@Test
	public void type2() {
		 System.setProperty("webdriver.chrome.driver","C:\\Users\\maash\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe" );
         ChromeDriver obj=new ChromeDriver();
         obj.get("https://demo.automationtesting.in/Register.html");
         SoftAssert s=new SoftAssert();
         s.assertEquals(obj.getTitle(),"Register");
         s.assertNotEquals(obj.getTitle(), "Register");
         WebElement ele=obj.findElement(By.linkText("WebTable"));
         s.assertTrue(ele.isDisplayed());
         s.assertFalse(ele.isSelected());
         obj.quit();
         s.assertAll();
         
	}       
}

package dependency;

import org.testng.annotations.Test;

public class d1format {
	//depend on method
	@Test(priority=0)
	public void m1()
	{
		System.out.println("hellooo");
	}
	@Test(priority=1,dependsOnMethods="m1")
	public void m2() {
		System.out.println("Congrats");
	}

}

package dependency;

import org.testng.annotations.Test;

public class d2format {
	@Test(priority=0,groups="KM")
	public void m1()
	{
		System.out.println("hellooo");
	}
	@Test(priority=1,groups="KM")
	public void m2() {
		System.out.println("Congrats");
	}
	@Test(priority=2,dependsOnGroups="KM")
	public void m3() {
		System.out.println("How are you");
	}

}

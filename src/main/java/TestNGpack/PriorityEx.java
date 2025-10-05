package testng_package;

import org.testng.annotations.Test;

public class PriorityEx 
{
	
	@Test(priority=-3)
	public void c_method()
	{
		System.out.println("C method");
	}
	
	@Test(priority=-2)
	public void b_method()
	{
		System.out.println("B method");
	}
	@Test(priority=0)
	public void a_method()
	{
		System.out.println("A method");
	}
	
	@Test(priority=5)
	public void e_method()
	{
		System.out.println("E method");
	}
	@Test(priority=4)
	public void d_method()
	{
		System.out.println("D method");
	}
}

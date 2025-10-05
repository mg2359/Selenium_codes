package TestNGpack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;


public class AssertionTestScripts
{
//author Raj
	
	@Test
	public void TC01_verifyTestAddition()
	{
		int ExpectedResult=25;
		int ActualResult=13+11;
		
		Assert.assertEquals(ActualResult,ExpectedResult,"Both are not equal");
	}
	  
	
	//author Sunil
	@Test
	public void TC02_verifyEvenNumber()
	{
	
		int num=16;
		Assert.assertTrue(num%2==0, "Number is not even");
		
	}
	
	//author Rishabh
	@Test
	public void TC03_verifyMultiplication()
	{
		int actualResult = 2*3;
		
		Assert.assertNotEquals(actualResult,6,"Both are equal");
		
	}
	
	//author Ravi
	@Test
	public void TC04_verifyOddNumber()
	{
		int num=8;

        Assert.assertNotEquals(num % 2, 0, "Number is not ODD");
		
	}
	
	
	
	
	
	
	
	
}

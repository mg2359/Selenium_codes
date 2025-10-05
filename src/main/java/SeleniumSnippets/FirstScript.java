package SeleniumSnippets;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FirstScript {
    WebDriver driver;

    @BeforeMethod
    public void Setup(){
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }


    @AfterMethod
    public void TearDown(){
        driver.close();
    }

    @Test
    public void InitialiseBrowser(){

        driver.findElement(By.xpath("(//input[@class='input_error form_input'])[1]")).sendKeys("standard_user");
        driver.findElement(By.xpath("(//input[@class='input_error form_input'])[2]")).sendKeys("secret_sauce");
        driver.findElement(By.xpath("//input[@class='submit-button btn_action']")).click();

        String actualText=driver.findElement(By.xpath("//span[@class='title']")).getText();
        String expectedText="Products";
        Assert.assertEquals(actualText,expectedText,"user not logged in");

    }
    @Test
    public void AddToCart() throws InterruptedException {

        driver.findElement(By.xpath("(//input[@class='input_error form_input'])[1]")).sendKeys("standard_user");
        driver.findElement(By.xpath("(//input[@class='input_error form_input'])[2]")).sendKeys("secret_sauce");
       // driver.switchTo().alert().accept();

        driver.findElement(By.xpath("//input[@class='submit-button btn_action']")).click();
        Thread.sleep(5000);
        driver.findElement(By.xpath("//div[contains(text(),'Sauce Labs Bike Light') ]")).click();
        driver.findElement(By.xpath("//button[contains( text(),'Add to cart')]")).click();
        driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
        driver.findElement(By.xpath("//button[@id='checkout']")).click();
        driver.findElement(By.xpath("//input[@id='first-name']")).sendKeys("mangesh");
        driver.findElement(By.xpath("//input[@id='last-name']")).sendKeys("ghadge");
        driver.findElement(By.xpath("//input[@id='postal-code']")).sendKeys("411041");
        driver.findElement(By.xpath("//input[@id='continue']")).click();
        driver.findElement(By.xpath("//button[@id='finish']")).click();



    }


}

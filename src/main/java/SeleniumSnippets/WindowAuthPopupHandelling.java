package SeleniumSnippets;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.IExpectedExceptionsHolder;
import org.testng.annotations.Test;

public class WindowAuthPopupHandelling {
    @Test
    public void handleAuth() {
        String username="admin";
        String password="admin";
        WebDriver driver = new ChromeDriver();
        driver.get("https://"+username+":"+password+"@"+"the-internet.herokuapp.com/basic_auth");

        String text = driver.findElement(By.xpath("//div[@class='example']//p[1]")).getText();
        System.out.println(text);
        String expected="Congratulations! You must have the proper credentials.";

        Assert.assertEquals(text.trim(),expected);
        try{
            Thread.sleep(200);
        }catch(InterruptedException e) {
         e.printStackTrace();}
        }

}

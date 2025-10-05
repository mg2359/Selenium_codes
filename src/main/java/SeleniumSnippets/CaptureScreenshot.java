package SeleniumSnippets;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;

public class CaptureScreenshot {
    @Test
    public void takeScreenshot(){
    WebDriver driver=new ChromeDriver();
    driver.get("https://the-internet.herokuapp.com/");
        File screenshotAs = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);


        try {
            FileHandler.copy(screenshotAs, new File("./snaps/img1.png"));

        }catch(IOException e){
            e.printStackTrace();
        }
        //to capture screenshot of particular element
        WebElement ele= driver.findElement(By.xpath("//a[normalize-space(text())='A/B Testing']"));
        File src=ele.getScreenshotAs(OutputType.FILE );
        try {
            FileHandler.copy(src,new File("./snaps/ele.jpg"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        driver.quit();





    }
}
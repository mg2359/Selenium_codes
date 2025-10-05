package SeleniumSnippets;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SecondScript {
    @BeforeTest
    public void setUp(){
        DesiredCapabilities capabilities=new DesiredCapabilities();
        capabilities.setCapability("build", "build name ");
        capabilities.setCapability("name","test name");
        capabilities.setCapability("platform","windows11");
        capabilities.setCapability("browser", "browsername");
        capabilities.setCapability("version","version number");
    }
    @Test
    public void titlePage(){
        WebDriver driver=new ChromeDriver();
        driver.get("https://letcode.in/test");
        String title=driver.getTitle();
        System.out.println("title");
        driver.close();
    }
}

package SeleniumSnippets;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class DropDownHandelling {
    @Test
    public void selectDropdown() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://letcode.in/test");

        // Example for single select dropdown
        WebElement dayDropdown = driver.findElement(By.id("dropdown")); // update with actual id
        Select sel = new Select(dayDropdown);
        sel.selectByVisibleText("friday");
        sel.deselectByIndex(2);
        sel.deselectByValue("friday");
        WebElement firstSelectedOption = sel.getWrappedElement();

        // Example for multi select dropdown
        WebElement multiDropdown = driver.findElement(By.id("multi")); // update with actual id
        Select countries = new Select(multiDropdown);
        countries.deselectByIndex(2);
        countries.selectByIndex(3);

        driver.quit();
    }

    public void handleAlert() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://letcode.in/test");
        Alert alert = driver.switchTo().alert();
        alert.getText();
        alert.sendKeys("mangesh ghadge");
        alert.accept();
        alert.dismiss();
        driver.quit();
    }

    @Test
    public void handlewindows() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://letcode.in/test");
        String parentWindow = driver.getWindowHandle();
        System.out.println(parentWindow);
        Set<String> windowHandles = driver.getWindowHandles();
        List<String> windows = new ArrayList<>(windowHandles);
        if (windows.size() > 1) {
            driver.switchTo().window(windows.get(1));
            String title = driver.getTitle();
            System.out.println("title of this window: " + title);
            driver.switchTo().window(parentWindow);
        }
        driver.quit();
    }

    public void handellingFrames() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://letcode.in/test");
        WebElement frameElement = driver.findElement(By.xpath("")); // update with actual xpath
        driver.switchTo().frame(frameElement);
        driver.findElement(By.id("fname")).sendKeys("mangesh");
        driver.findElement(By.id("lname")).sendKeys("ghadge");
        WebElement innerFrame = driver.findElement(By.id("")); // update with actual id
        driver.switchTo().frame(innerFrame);
        driver.switchTo().parentFrame();
        driver.switchTo().defaultContent();
        driver.quit();
    }
}

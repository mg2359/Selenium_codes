package SeleniumSnippets;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;

public class FileUploadAndDownload {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://blueimp.github.io/jQuery-File-Upload/");
        WebElement uploadEle = driver.findElement(By.xpath("//button[@type='submit']//span[1]"));
        File file=new File("./logo.png");
        driver.findElement(By.xpath("//button[contains(@class,'btn btn-primary')]//span[1]"));
        boolean displayed;
    }
}

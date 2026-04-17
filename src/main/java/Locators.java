import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.sql.Driver;
import java.time.Duration;

public class Locators {

    public static void main(String[] args){
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://rahulshettyacademy.com/locatorspractice/");
        String username = "Mohit";
        String password = "rahulshettyacademy";
        driver.findElement(By.id("inputUsername")).sendKeys(username);
        driver.findElement(By.name("inputPassword")).sendKeys(password);
        driver.findElement(By.className("signInBtn")).click();
        //driver.findElement(By.tagName("h2")).getText();
        String actualresult = driver.findElement(By.xpath("//div[@class='login-container']/child::h2")).getText();
        Assert.assertEquals(actualresult,"Hello "+username+",");
        driver.findElement(By.xpath("//button[contains(text(),'Log Out')]")).click();

    }
}
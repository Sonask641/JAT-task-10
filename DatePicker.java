package JatTask10;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePicker {
    public static void main(String[] args) throws InterruptedException {
       
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://jqueryui.com/datepicker/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
        driver.switchTo().frame(driver.findElement(By.className("demo-frame")));
        WebElement dateBox = driver.findElement(By.id("datepicker"));
        dateBox.click();

        driver.findElement(By.xpath("//span[text()='Next']")).click();

        // Select the date "22"
        driver.findElement(By.xpath("//a[text()='22']")).click();

        //  Print the selected date
        System.out.println("Selected Date: " + dateBox.getAttribute("value"));
        
        driver.quit();
    }
}


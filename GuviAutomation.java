package JatTask10;

import java.awt.AWTException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class GuviAutomation {

	public static void main(String[] args) {
		RemoteWebDriver driver = new ChromeDriver();
		driver.get("https://www.guvi.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		WebElement SignupButton = driver.findElement(By.xpath("//a[text()='Sign up']"));
		SignupButton.click();
		WebElement name =driver.findElement(By.xpath("//input[@id='name']"));
		name.sendKeys("Sona s kumar");
		WebElement email = driver.findElement(By.xpath("//input[@id='email']"));
		email.sendKeys("sonasunju8467@gmail.com");
		WebElement password =driver.findElement(By.xpath("//input[@id='password']"));
		password.sendKeys("Sonasunju8467@");
		WebElement ph =driver.findElement(By.xpath("//input[@id='mobileNumber']"));
		ph.sendKeys("6238074663");
		WebElement signup = driver.findElement(By.xpath("//a[@id='signup-btn']"));
		signup.click();
		if(signup.isDisplayed()) {
			System.out.println("Sign up successfull");
		}else {
			System.out.println("sign up failed");
		}
		driver.navigate().back();
		
	   WebElement loginbutton =driver.findElement(By.xpath("//a[@id='login-btn']"));
	    loginbutton.click();
	    WebElement email1 =driver.findElement(By.xpath("//input[@id='email']"));
	    email1.sendKeys("sksona641@gmail.com");
	    WebElement pass = driver.findElement(By.xpath("//input[@id='password']"));
	    pass.sendKeys("Sonasunju8467@");
	    WebElement LoginButton2=driver.findElement(By.xpath("//a[@id='login-btn']"));
	    LoginButton2.click();
	    if(LoginButton2.isDisplayed()) {
	    	System.out.println("Login successfull");
	    }else {System.out.println("login failed");
	    }
	 driver.quit();
	}
	
}
	



package JatTask10;


	import java.time.Duration;

import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.interactions.Actions;

	public class DragDrop {
		
	    public static void main(String[] args) throws InterruptedException {
	        
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        //  Open the droppable page
	        driver.get("https://jqueryui.com/droppable/");
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(90));

	        //  Switch to iframe
	        driver.switchTo().frame(driver.findElement(By.className("demo-frame")));

	        //  Find source drag element and target drop element
	        WebElement source = driver.findElement(By.id("draggable"));
	        WebElement target = driver.findElement(By.id("droppable"));

	        // Perform drag and drop
	        Actions actions = new Actions(driver);
	        actions.dragAndDrop(source, target).perform();

	        String textAfterDrop = target.getText();
	        if (textAfterDrop.equals("Dropped!")) {
	            System.out.println(" Drag and Drop successful!");
	        } else {
	            System.out.println("❌Drag and Drop failed!");
	        }
	        driver.quit();
	    }
	}

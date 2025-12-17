package SeleniumUtility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHover {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.myntra.com");
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		WebElement beauty = driver.findElement(By.xpath("//a[@data-group='beauty']"));
		act.moveToElement(beauty).perform();
		WebElement Kajal = driver.findElement(By.xpath("//a[text()='Kajal']"));
		Thread.sleep(2000);
		Kajal.click();	
	}

}


package SeleniumUtility;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardSendKeys {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		act.keyDown(Keys.TAB).perform();
		Thread.sleep(2000);
		act.keyDown(Keys.TAB).perform();
		Thread.sleep(2000);
		act.keyDown(Keys.TAB).perform();
		Thread.sleep(2000);
		act.keyDown(Keys.TAB).perform();
		Thread.sleep(2000);
		act.keyDown(Keys.TAB).perform();
		Thread.sleep(2000);
		act.keyDown(Keys.TAB).perform();
		Thread.sleep(2000);
		act.sendKeys("Mobile").perform();
		Thread.sleep(2000);
		driver.close();
		
	}

}
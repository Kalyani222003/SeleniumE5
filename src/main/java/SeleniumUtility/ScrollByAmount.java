package SeleniumUtility;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollByAmount {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Static.html");
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		act.scrollByAmount(0, 1000).perform();
		Thread.sleep(2000);
		act.scrollByAmount(0, -500).perform();
		Thread.sleep(2000);
		driver.close();
	}

}

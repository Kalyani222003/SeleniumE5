package POM;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Dashboard {
	
	@FindBy(xpath="//button[text()=' Upgrade']")
	private WebElement upgrade;
	
	@FindBy(xpath = "//span[@class='oxd-userdropdown-tab']")
	private WebElement profile;
	
	@FindBy(xpath="//a[text()='About']")
	private WebElement About;
	
	@FindBy(xpath = "//a[text()='Support']")
	private WebElement Support;

	@FindBy(xpath="//a[text()='(1) Pending Self Review']")
	private WebElement pending_self_review;
	
	@FindBy(xpath="(//button[@type='button'])[1]")
	private WebElement Open_Close_Menu;
	
	@FindBy(xpath="(//button[@type='button'])[3]")
	private WebElement Help;
	
	@FindBy(xpath="(//button[@type='button'])[9]")
	private WebElement Timesheets;
	
	@FindBy(xpath="(//a[@class='oxd-main-menu-item'])[8]")
	private WebElement DashBoard;
	
	@FindBy(xpath="//span[text()='Administration']")
	private WebElement Administration;
	
	
	public Dashboard(WebDriver driver)
	{
		PageFactory.initElements( driver,this);
	}
	public void upgrade()
	{
		upgrade.click();
	}
	public void profile()
	{
		profile.click();
	}
	public void About ()
	{
		About.click();
	}
	public void Support()
	{
		Support.click();
	}
	public void pending_self_review()
	{
		pending_self_review.click();
	}
	public void Timesheets()
	{
		Timesheets.click();
	}
	public void DashBoard()
	{
		DashBoard.click();
	}
	public void Help()
	{
		Help.click();
	}
	public void Open_Close_Menu()
	{
		Open_Close_Menu.click();
	}
	public void Administration()
	{
		Administration.click();
	}		
}
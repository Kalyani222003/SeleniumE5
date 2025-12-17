package POM;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LeavePage {

    @FindBy(xpath="//span[text()='Leave']")
    private WebElement leaveMenu;

    @FindBy(xpath="//a[text()='Apply']")
    private WebElement applyLeave;

    @FindBy(xpath="//a[text()='My Leave']")
    private WebElement myLeave;

    @FindBy(xpath="(//div[@class='oxd-select-text-input'])[1]")
    private WebElement leaveTypeDropdown;

    @FindBy(xpath="//input[@placeholder='yyyy-mm-dd']")
    private WebElement fromDate;

    @FindBy(xpath="(//input[@placeholder='yyyy-mm-dd'])[2]")
    private WebElement toDate;

    @FindBy(xpath="//textarea")
    private WebElement comment;

    @FindBy(xpath="//button[text()=' Apply ']")
    private WebElement applyBtn;

    @FindBy(xpath="//button[text()=' Search ']")
    private WebElement searchBtn;

    @FindBy(xpath="//h6[text()='Apply Leave']")
    private WebElement applyLeaveHeader;

    public LeavePage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public void clickLeaveMenu() {
        leaveMenu.click();
    }

    public void clickApplyLeave() {
        applyLeave.click();
    }

    public void clickMyLeave() {
        myLeave.click();
    }

    public void selectLeaveType() {
        leaveTypeDropdown.click();
    }

    public void enterFromDate(String fDate) {
        fromDate.sendKeys(fDate);
    }

    public void enterToDate(String tDate) {
        toDate.sendKeys(tDate);
    }

    public void enterComment(String text) {
        comment.sendKeys(text);
    }

    public void clickApply() {
        applyBtn.click();
    }

    public void clickSearch() {
        searchBtn.click();
    }

    public boolean isApplyLeavePageDisplayed() {
        return applyLeaveHeader.isDisplayed();
    }
}


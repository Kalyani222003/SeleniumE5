package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminPage {

    @FindBy(xpath="//span[text()='User Management']")
    private WebElement userManagement;

    @FindBy(xpath="//a[text()='Users']")
    private WebElement users;

    @FindBy(xpath="//button[text()=' Add ']")
    private WebElement addButton;

    @FindBy(xpath="(//div[@class='oxd-select-text-input'])[1]")
    private WebElement userRoleDropdown;

    @FindBy(xpath="//input[@placeholder='Type for hints...']")
    private WebElement employeeName;

    @FindBy(xpath="(//div[@class='oxd-select-text-input'])[2]")
    private WebElement statusDropdown;

    @FindBy(xpath="(//input[@class='oxd-input oxd-input--active'])[2]")
    private WebElement username;

    @FindBy(xpath="(//input[@type='password'])[1]")
    private WebElement password;

    @FindBy(xpath="(//input[@type='password'])[2]")
    private WebElement confirmPassword;

    @FindBy(xpath="//button[text()=' Save ']")
    private WebElement saveButton;

    public AdminPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public void clickUserManagement() {
        userManagement.click();
    }

    public void clickUsers() {
        users.click();
    }

    public void clickAddButton() {
        addButton.click();
    }

    public void selectUserRole() {
        userRoleDropdown.click();
    }

    public void enterEmployeeName(String name) {
        employeeName.sendKeys(name);
    }

    public void selectStatus() {
        statusDropdown.click();
    }

    public void enterUsername(String uname) {
        username.sendKeys(uname);
    }

    public void enterPassword(String pwd) {
        password.sendKeys(pwd);
    }

    public void enterConfirmPassword(String cpwd) {
        confirmPassword.sendKeys(cpwd);
    }

    public void clickSave() {
        saveButton.click();
    }
}

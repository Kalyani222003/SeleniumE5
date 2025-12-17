package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PimPage {

    @FindBy(xpath="//span[text()='PIM']")
    private WebElement pimMenu;

    @FindBy(xpath="//a[text()='Employee List']")
    private WebElement employeeList;

    @FindBy(xpath="//a[text()='Add Employee']")
    private WebElement addEmployee;

    @FindBy(name="firstName")
    private WebElement firstName;

    @FindBy(name="middleName")
    private WebElement middleName;

    @FindBy(name="lastName")
    private WebElement lastName;

    @FindBy(xpath="//button[text()=' Save ']")
    private WebElement saveBtn;

    @FindBy(xpath="//input[@placeholder='Search']")
    private WebElement searchEmployee;

    @FindBy(xpath="//button[text()=' Search ']")
    private WebElement searchBtn;

    @FindBy(xpath="//h6[text()='Add Employee']")
    private WebElement addEmployeeHeader;

    public PimPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
    
    public void clickPimMenu() {
        pimMenu.click();
    }

    public void clickEmployeeList() {
        employeeList.click();
    }

    public void clickAddEmployee() {
        addEmployee.click();
    }

    public void enterFirstName(String fname) {
        firstName.sendKeys(fname);
    }
    
    public void enterMiddleName(String mname) {
        middleName.sendKeys(mname);
    }

    public void enterLastName(String lname) {
        lastName.sendKeys(lname);
    }

    public void clickSave() {
        saveBtn.click();
    }

    public void searchEmployee(String name) {
        searchEmployee.sendKeys(name);
    }

    public void clickSearch() {
        searchBtn.click();
    }

    public boolean isAddEmployeePageDisplayed() {
        return addEmployeeHeader.isDisplayed();
    }
}



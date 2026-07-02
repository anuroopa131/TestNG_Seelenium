package pageObjects;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;

public class AccountSettingsPage extends BaseobjectPage {

    public AccountSettingsPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//a[@title='My Account']")
    WebElement myAccountDropdownIcon;

    @FindBy(xpath = "//div[contains(@class,'display-flex') and contains(text(),'Account Settings')]")
    WebElement accountSettingsOption;

    @FindBy(xpath = "//strong[contains(@class,'form-current-value')]/following-sibling::div/button")
    WebElement editPhoneButton;

    @FindBy(name = "MobilePhoneCountry")
    WebElement countryDropdown;

    @FindBy(xpath = "//input[@aria-label='Cell Phone']")
    WebElement phoneNumberField;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement savePhoneButton;

    @FindBy(xpath = "//span[contains(@class,'error')] | //div[contains(@class,'error')]")
    WebElement errorMessage;

    @FindBy(xpath = "//span[contains(@class,'success')] | //div[contains(@class,'toast')]")
    WebElement successMessage;

    @FindBy(xpath = "//strong[@class='form-current-value no-margin' and @translate='no']/following-sibling::button")
    WebElement editNameButton;

    @FindBy(xpath = "//label[text()='First and Last Name']/following-sibling::input")
    WebElement displayNameField;

    @FindBy(xpath = "//div[@class='form-cell']/button[normalize-space()='Update']")
    WebElement updateNameButton;
    
    @FindBy(xpath = "//p[contains(text(),'Please input valid mobile phone number')]")
    WebElement invalidPhoneError;

    public void navigateToAccountSettings() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement icon = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//a[@title='My Account']")));
        icon.click();

        WebElement settingsOption = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//div[contains(@class,'display-flex') and contains(text(),'Account Settings')]")));
        settingsOption.click();
    }

    public void clickEditPhoneButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement editBtn = wait.until(ExpectedConditions.elementToBeClickable(
        	    By.xpath("//strong[contains(@class,'form-current-value')]/following-sibling::div/button")));

        editBtn.click();

        wait.until(ExpectedConditions.visibilityOf(phoneNumberField));
    }

    public void selectCountryCode(String country) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement dropdown = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.name("MobilePhoneCountry")));

        Select select = new Select(dropdown);
        select.selectByVisibleText(country);
    }

    public void enterPhoneNumber(String number) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement phoneField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//input[@aria-label='Cell Phone']")));

        phoneField.clear();
        phoneField.sendKeys(number);
    }
    
    public boolean isInvalidPhoneErrorDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(invalidPhoneError));
            return invalidPhoneError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clearPhoneField() {
        phoneNumberField.clear();
    }

    public String getPhoneFieldValue() {
        return phoneNumberField.getAttribute("value");
    }

    public void clickSavePhone() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement saveBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[@type='submit']")));

        saveBtn.click();
    }
    
    public boolean isErrorMessageDisplayed() {
        try {
            return errorMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isSuccessMessageDisplayed() {
        try {
            return successMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickEditNameButton() {
        editNameButton.click();
        new WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.visibilityOf(displayNameField));
    }

    public void enterDisplayName(String name) {
        displayNameField.clear();
        displayNameField.sendKeys(name);
    }

    public void clickUpdateName() {
        updateNameButton.click();
    }

    public String getDisplayNameValue() {
        return displayNameField.getAttribute("value");
    }
}
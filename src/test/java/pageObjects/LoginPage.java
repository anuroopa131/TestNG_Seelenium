package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BaseobjectPage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//i[@aria-label='icon of my account']")
    WebElement myAccountIcon;

    @FindBy(id = "labeled-input-signEmail")
    WebElement emailField;

    @FindBy(id = "signInSubmit")
    WebElement continueOrSignInButton;

    @FindBy(id = "labeled-input-password")
    WebElement passwordField;

    public void clickMyAccountIcon() {
        myAccountIcon.click();
    }

    public void enterEmail(String email) {
        emailField.clear();
        emailField.sendKeys(email);
    }

    public void clickContinueOrSignIn() {
        continueOrSignInButton.click();
    }

    public void enterPassword(String password) {
        passwordField.clear();
        passwordField.sendKeys(password);
    }
}
package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddToCart extends BaseobjectPage {

    public AddToCart(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//input[@title='Search Site']")
    WebElement searchBox;

    @FindBy(xpath = "//button[@aria-label='Search']")
    WebElement searchButton;
    
    @FindBy(xpath = "//a[@title='Shopping Cart']")
    WebElement shoppingCart;

 
    @FindBy(xpath = "(//button[contains(@class,'btn-primary') and contains(@title,'to cart')])[1]")
    WebElement firstAddToCartButton;
    
    @FindBy(xpath = "//i[@class='fas fa-times']")
    WebElement cartCloseButton;

    public void searchProduct(String productName) {
        searchBox.clear();
        searchBox.sendKeys(productName);
    }

    public void clickSearch() {
        searchButton.click();
    }

    public void addFirstProductToCart() {
        firstAddToCartButton.click();
    }
    public void closeCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement close =
            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@aria-label='Close']")));

        close.click();
    }
    
    public void openShoppingCart() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(shoppingCart)).click();
    }
}
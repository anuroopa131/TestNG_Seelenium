package testCasesClass;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.By;
import java.time.Duration;
import baseTestClass.Baseclasses;

public class TC001_Login extends Baseclasses {

    @Test
    public void enterEmailAndContinue() {
        login.clickMyAccountIcon();
        login.enterEmail("anuroopa131@gmail.com");
        login.clickContinueOrSignIn();
        login.enterPassword("Hello@123");
        login.clickContinueOrSignIn();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//div[contains(@class,'header2021-nav-title') and contains(text(),'Welcome')]")));

        String currentUrl = driver.getCurrentUrl();
        System.out.println("URL after login attempt: " + currentUrl);

        Assert.assertTrue(currentUrl.contains("newegg.com") && !currentUrl.contains("signin"),
            "Login did not complete - still on a signin/identity page. Current URL: " + currentUrl);
    }
}
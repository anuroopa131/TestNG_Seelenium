package testCasesClass;

import org.testng.Assert;
import org.testng.annotations.Test;

import baseTestClass.Baseclasses;

public class TC003_AccountSettings extends Baseclasses {

    @Test(dependsOnMethods = "testCasesClass.TC001_Login.enterEmailAndContinue")
    public void changePhoneNumber_Invalid() {

        accountSettings.navigateToAccountSettings();
        accountSettings.clickEditPhoneButton();
        accountSettings.selectCountryCode("US +1");
        accountSettings.clearPhoneField();
        accountSettings.enterPhoneNumber("678098");

        accountSettings.clickSavePhone();

        Assert.assertTrue(accountSettings.isInvalidPhoneErrorDisplayed(),
                "Error message was not displayed for invalid phone number.");
    }
    @Test(dependsOnMethods = "changePhoneNumber_Invalid")
    public void changePhoneNumber_Valid() {

        accountSettings.selectCountryCode("QA +974");
        accountSettings.clearPhoneField();
        accountSettings.enterPhoneNumber("54678");
        accountSettings.clickSavePhone();

    }
}
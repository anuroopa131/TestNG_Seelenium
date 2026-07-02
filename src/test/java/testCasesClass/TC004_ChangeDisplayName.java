package testCasesClass;

import org.testng.Assert;
import org.testng.annotations.Test;
import baseTestClass.Baseclasses;

public class TC004_ChangeDisplayName extends Baseclasses {

    @Test(dependsOnMethods = "testCasesClass.TC001_Login.enterEmailAndContinue")
    public void changeDisplayName() {
    	 accountSettings.navigateToAccountSettings();
        accountSettings.clickEditNameButton();
        accountSettings.enterDisplayName("Jinjjjj");
        accountSettings.clickUpdateName();

        Assert.assertEquals(accountSettings.getDisplayNameValue(), "Jinjjjj",
            "Display name was not updated correctly");
    }
}
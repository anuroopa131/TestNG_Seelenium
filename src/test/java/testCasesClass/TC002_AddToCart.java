package testCasesClass;

import org.testng.annotations.Test;
import baseTestClass.Baseclasses;

public class TC002_AddToCart extends Baseclasses {

	@Test(dependsOnMethods = "testCasesClass.TC001_Login.enterEmailAndContinue")
	public void searchAndAddToCart() {
	    driver.get("https://www.newegg.com");

	    addToCart.searchProduct("alarm clock");
	    addToCart.clickSearch();
	    addToCart.addFirstProductToCart();
	    addToCart.closeCart();
        addToCart.openShoppingCart();
	    }
	}

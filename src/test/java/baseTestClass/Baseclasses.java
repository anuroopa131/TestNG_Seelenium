package baseTestClass;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;

import io.github.bonigarcia.wdm.WebDriverManager;
import pageObjects.AccountSettingsPage;
import pageObjects.AddToCart;
import pageObjects.LoginPage;

public class Baseclasses {
    public static WebDriver driver;
    public LoginPage login;
    public AddToCart addToCart;
    public AccountSettingsPage accountSettings;

    @BeforeClass
    public void setUp() {
        if (driver == null) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.get("https://secure.newegg.com/login/signin");
        }
        login = new LoginPage(driver);
        addToCart = new AddToCart(driver);
        accountSettings = new AccountSettingsPage(driver);
    }
    
   

    
}
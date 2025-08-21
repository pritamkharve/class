package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import pages.AmazonPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class AmazonTest1 {
    WebDriver driver;
    AmazonPage amazonPage;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in/");
        amazonPage = new AmazonPage(driver);
    }

    @DataProvider(name = "products")
    public Object[][] getData() {
        return new Object[][]{
                {"Teddy"},
                {"money plant"}
        };
    }

    @Test(dataProvider = "products")
    public void addProductsToCart(String product) {
        amazonPage.searchProduct(product);
        amazonPage.openFirstProduct();

        // switch to new tab
        for (String handle : driver.getWindowHandles()) {
            driver.switchTo().window(handle);
        }

        amazonPage.addToCart();
        amazonPage.goToHomePage();
    }

//    @AfterClass
//    public void tearDown() {
//        driver.quit();
//    }
}

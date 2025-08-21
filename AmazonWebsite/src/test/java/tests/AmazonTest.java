package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import pages.HomePage;
import pages.ProductPage;

import java.time.Duration;

public class AmazonTest {
    WebDriver driver;
    HomePage homePage;
    ProductPage productPage;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in/");

        homePage = new HomePage(driver);
        productPage = new ProductPage(driver);
    }

    @Test
    public void searchAndAddMultipleProducts() {
        String[] products = {"iPhone 14", "Samsung Galaxy S23", "OnePlus 12"};

        for (String product : products) {
            homePage.searchProduct(product);
            productPage.scrollAndAddToCart();
            productPage.goToHomePage();
        }
    }

//    @AfterClass
//    public void tearDown() {
//        driver.quit();
//    }
}

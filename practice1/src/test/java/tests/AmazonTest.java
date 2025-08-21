package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;
 import utils.ExcelUtils;

public class AmazonTest {
    WebDriver driver;
    BrowserSetup setup;

    @BeforeClass
    public void setUp() {
        setup = new BrowserSetup();
        driver = setup.startBrowser();
        driver.get("https://www.amazon.in/");
    }

    @DataProvider(name = "excelData")
    public Object[][] getDataFromExcel() {
        String excelPath = System.getProperty("user.dir") + "/testdata/products.xlsx";
        return ExcelUtils.getExcelData(excelPath, "excelData");
    }

    @Test(dataProvider = "excelData")
    public void searchProduct(String productName) throws InterruptedException {
        driver.findElement(By.id("twotabsearchtextbox")).clear();
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys(productName);
        driver.findElement(By.id("nav-search-submit-button")).click();
        Thread.sleep(2000);
        Assert.assertTrue(driver.getTitle().toLowerCase().contains(productName.toLowerCase()),
                "Product search failed for: " + productName);
    }

    @AfterClass
    public void tearDown() {
        setup.closeBrowser();
    }
}
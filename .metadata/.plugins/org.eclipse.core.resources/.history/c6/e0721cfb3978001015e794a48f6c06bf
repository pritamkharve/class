package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProductPage {
    WebDriver driver;

    By addToCartBtn = By.xpath("(//input[@title='Add to Shopping Cart'])[2]");
    By amazonLogo = By.id("nav-logo-sprites");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public void scrollAndAddToCart() {
        WebElement addCart = driver.findElement(addToCartBtn);

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", addCart);
        try { Thread.sleep(1000); } catch (InterruptedException e) { e.printStackTrace(); }
        addCart.click();
    }

    public void goToHomePage() {
        driver.findElement(amazonLogo).click();
    }
}

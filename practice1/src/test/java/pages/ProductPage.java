package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.Set;

public class ProductPage {
	public WebDriver driver;
	public WebDriverWait wait;

	public By addToCartId = By.id("add-to-cart-button");
	public By addToCartName = By.name("submit.add-to-cart");
    // Protection plan popup "No Thanks" and close
	public By noThanks = By.id("attachSiNoCoverage");
	public By closeAttach = By.id("attach-close_sideSheet-link");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void switchToNewTabIfOpened() {
        String current = driver.getWindowHandle();
        Set<String> all = driver.getWindowHandles();
        if (all.size() > 1) {
            for (String h : all) {
                if (!h.equals(current)) {
                    driver.switchTo().window(h);
                    break;
                }
            }
        }
    }

    public void addToCart() {
        // Ensure button in view & clickable
        WebElement btn = findAddToCartButton();
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", btn);
        wait.until(ExpectedConditions.elementToBeClickable(btn)).click();

        // Optional: handle warranty/side sheet
        dismissAttachSideSheet();
    }

    public WebElement findAddToCartButton() {
        try {
            return wait.until(ExpectedConditions.presenceOfElementLocated(addToCartId));
        } catch (TimeoutException e) {
            return wait.until(ExpectedConditions.presenceOfElementLocated(addToCartName));
        }
    }

    public void dismissAttachSideSheet() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(6))
                    .until(ExpectedConditions.elementToBeClickable(noThanks)).click();
        } catch (Exception ignored) { }
        try {
            new WebDriverWait(driver, Duration.ofSeconds(6))
                    .until(ExpectedConditions.elementToBeClickable(closeAttach)).click();
        } catch (Exception ignored) { }
    }
}

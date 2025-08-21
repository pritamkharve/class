package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class HomePage {
    public WebDriver driver;
    public WebDriverWait wait;

    public By searchBox = By.id("twotabsearchtextbox");
    public By searchSubmit = By.id("nav-search-submit-button");
    public By cookieAccept = By.id("sp-cc-accept"); // EU cookie banner (ignore if not present)

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void open() {
        driver.get("https://www.amazon.in/");
        maybeAcceptCookies();
    }

    public void maybeAcceptCookies() {
        try {
            WebElement el = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(cookieAccept));
            el.click();
        } catch (TimeoutException | NoSuchElementException ignored) { }
    }

    public void searchFor(String keyword) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox)).clear();
        driver.findElement(searchBox).sendKeys(keyword);
        driver.findElement(searchSubmit).click();
    }
}

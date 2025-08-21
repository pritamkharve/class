package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

public class ResultPage {
	public WebDriver driver;
	public WebDriverWait wait;

	public By resultsBlock = By.cssSelector("div.s-main-slot");
	public By resultCards = By.cssSelector("div.s-main-slot div[data-component-type='s-search-result']");
	public By resultTitleLink = By.cssSelector("h2 a");

    public ResultPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void clickFirstResult() {
        wait.until(ExpectedConditions.presenceOfElementLocated(resultsBlock));
        List<WebElement> cards = driver.findElements(resultCards);

        for (WebElement card : cards) {
            try {
                WebElement link = card.findElement(resultTitleLink);
                if (link.isDisplayed() && link.isEnabled()) {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", link);
                    wait.until(ExpectedConditions.elementToBeClickable(link)).click();
                    return;
                }
            } catch (NoSuchElementException ignored) { }
        }
        throw new NoSuchElementException("No clickable search result found");
    }
}

package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchResultPage {
    WebDriver driver;

    
    By firstProduct = By.xpath("(//span[text()='Apple iPhone 14 (256 GB) - Midnight'])[2]");
    public SearchResultPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickFirstProduct() {
        driver.findElement(firstProduct).click();
    }
}

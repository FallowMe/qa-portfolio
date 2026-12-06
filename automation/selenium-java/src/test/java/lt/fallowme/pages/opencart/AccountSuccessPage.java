package lt.fallowme.pages.opencart;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AccountSuccessPage extends BasePage {

    public AccountSuccessPage(WebDriver driver) {
        super(driver);
    }

    private static final By SUCCESS_MESSAGE = By.cssSelector("#content p");

    public String getSuccessMessage() {
        wait.until(ExpectedConditions.urlContains("route=account/success"));
        return wait.until(currentDriver -> {
            try {
                // Resolve and read the element again on each poll if the DOM changes.
                WebElement message = currentDriver.findElement(SUCCESS_MESSAGE);
                return message.isDisplayed() ? message.getText() : null;
            } catch (StaleElementReferenceException ignored) {
                return null;
            }
        });
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}

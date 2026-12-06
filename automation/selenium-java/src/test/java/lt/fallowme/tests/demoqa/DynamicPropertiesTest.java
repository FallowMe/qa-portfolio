package lt.fallowme.tests.demoqa;

import lt.fallowme.base.TestBase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DynamicPropertiesTest extends TestBase {
    @BeforeEach
    void openDynamicPropertiesPage() {
        driver.get("https://demoqa.com/dynamic-properties");
        // Make sure the dynamic-properties controls have rendered before checking initial states.
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("enableAfter")));
    }

    @Test
    void buttonBecomesEnabled() {
        By button = By.id("enableAfter");
        WebElement initialButton = wait.until(ExpectedConditions.presenceOfElementLocated(button));
        assertFalse(initialButton.isEnabled(), "Button should initially be disabled");
        WebElement enabledButton = wait.until(ExpectedConditions.elementToBeClickable(button));
        assertTrue(enabledButton.isEnabled(), "Button should become enabled");
    }

    @Test
    void buttonBecomesVisible() {
        By button = By.id("visibleAfter");
        boolean initiallyVisible = driver.findElements(button).stream().anyMatch(WebElement::isDisplayed);
        assertFalse(initiallyVisible, "Button should initially be absent or hidden");
        WebElement visibleButton = wait.until(ExpectedConditions.visibilityOfElementLocated(button));
        assertTrue(visibleButton.isDisplayed(), "Button should become visible");
    }

    @Test
    void buttonChangesColor() {
        By button = By.id("colorChange");
        WebElement initialButton = wait.until(ExpectedConditions.presenceOfElementLocated(button));
        String initialColor = Color.fromString(initialButton.getCssValue("color")).asHex();
        assertNotEquals("#dc3545", initialColor, "Button should not initially have the final color");
        wait.until(ExpectedConditions.attributeContains(button, "class", "text-danger"));
        wait.until(d -> Color.fromString(d.findElement(button).getCssValue("color")).asHex().equals("#dc3545"));
        String finalColor = Color.fromString(driver.findElement(button).getCssValue("color")).asHex();
        assertEquals("#dc3545", finalColor, "Button should have the expected final color");
        assertNotEquals(initialColor, finalColor, "Button color should change");
    }
}

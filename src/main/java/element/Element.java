package element;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.support.ui.Select;
import utility.WebDriverHelper;

public class Element
{
    By by;

    public Element(By by)
    {
        this.by = by;
    }

    public void click() {
        try {
            // Find the element and validate it's clickable before attempting to click
            WebElement element = WebDriverHelper.driver.findElement(by);
            if (!element.isDisplayed() || !element.isEnabled()) {
                throw new IllegalStateException("Element is not clickable: " + by.toString());
            }
            element.click();
        } catch (NoSuchElementException e) {
            // Provide clear error message when element is not found
            throw new NoSuchElementException("Element not found: " + by.toString(), e);
        } catch (WebDriverException e) {
            // Handle other WebDriver related exceptions
            throw new WebDriverException("Failed to click element: " + by.toString(), e);
        }
    }

    public void sendText(String text) {
        try {
            // Find the element and validate it's available for text input
            WebElement element = WebDriverHelper.driver.findElement(by);
            if (!element.isDisplayed() || !element.isEnabled()) {
                throw new IllegalStateException("Element is not available for text input: " + by.toString());
            }
            element.sendKeys(text);
        } catch (NoSuchElementException e) {
            // Provide clear error message when element is not found
            throw new NoSuchElementException("Element not found: " + by.toString(), e);
        } catch (WebDriverException e) {
            // Handle other WebDriver related exceptions
            throw new WebDriverException("Failed to send text to element: " + by.toString(), e);
        }
    }

    public void selectIt(String country) {
        try {
            // Find the element and validate it's available for selection
            WebElement element = WebDriverHelper.driver.findElement(by);
            if (!element.isDisplayed() || !element.isEnabled()) {
                throw new IllegalStateException("Select element is not available: " + by.toString());
            }
            Select select = new Select(element);
            select.selectByValue(country);
        } catch (NoSuchElementException e) {
            // Provide clear error message when element is not found
            throw new NoSuchElementException("Select element not found: " + by.toString(), e);
        } catch (WebDriverException e) {
            // Handle other WebDriver related exceptions including invalid select options
            throw new WebDriverException("Failed to select option '" + country + "' from element: " + by.toString(), e);
        }
    }
}
udhshdskfs

package testexecution;

import application.MatillionLandingApp;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import static org.junit.Assert.*;
import webdriver.WebDriverHelper;

public class LandingAppCreation extends TestRunner {
    //Runs the tests with either mvn-test from the terminal extends the Before/After annotations from TestRunner

    @Test
    public void createPage() {
        // Fixed: Implemented actual test logic with proper test structure
        
        // Arrange - Initialize the application under test
        MatillionLandingApp app = new MatillionLandingApp();
        
        // Act - Execute the page definition setup
        app.orgName.setPageDef();
        
        // Assert - Verify the expected behavior
        WebElement orgNameField = WebDriverHelper.driver.findElement(By.id("orgname"));
        assertEquals("SWAT", orgNameField.getAttribute("value"));
        
        // Additional assertion to verify page is properly loaded
        assertNotNull("Organization name field should be present", orgNameField);
        assertTrue("Organization name field should be displayed", orgNameField.isDisplayed());
    }
}
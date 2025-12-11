ertertertrtrty
package testexecution;

import application.MatillionLandingApp;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utils.WebDriverHelper;

import static org.junit.Assert.*;

public class LandingAppCreation extends TestRunner {
    //Runs the tests with either mvn-test from the terminal extends the Before/After annotations from TestRunner

    @Test
    public void createPage() {
        // Reference to main Class name in application folder
        // Classname.object.page
        
        // Initialize the landing page with organization data
        MatillionLandingApp.orgName.setPageDef();
        
        // Verify that the organization name field is properly set and displayed
        WebElement orgField = WebDriverHelper.driver.findElement(By.id("orgname"));
        
        // Assert that the organization field has the expected value
        assertEquals("SWAT", orgField.getAttribute("value"));
        
        // Assert that the organization field is visible to the user
        assertTrue("Organization field should be displayed", orgField.isDisplayed());
        
        // Assert that the organization field is enabled for interaction
        assertTrue("Organization field should be enabled", orgField.isEnabled());
    }
}
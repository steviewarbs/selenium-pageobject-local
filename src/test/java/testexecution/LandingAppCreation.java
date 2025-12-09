yghjgjgj

package testexecution;

import application.MatillionLandingApp;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import webdriverhelper.WebDriverHelper;
import static org.junit.Assert.*;

public class LandingAppCreation extends TestRunner {
    //Runs the tests with either mvn-test from the terminal extends the Before/After annotations from TestRunner

    @Test
    public void createPage() {
        // Reference to main Class name in application folder
        // Classname.object.page
        
        // Execute the page creation functionality
        MatillionLandingApp.orgName.setPageDef();
        
        // Add assertion to verify the organization name field was properly set
        WebElement orgField = WebDriverHelper.driver.findElement(By.id("orgname"));
        assertNotNull("Organization name field should be present", orgField);
        assertEquals("Organization name should be set to 'SWAT'", "SWAT", orgField.getAttribute("value"));
        
        // Additional assertion to verify the field is displayed and enabled
        assertTrue("Organization name field should be displayed", orgField.isDisplayed());
        assertTrue("Organization name field should be enabled", orgField.isEnabled());
    }
}
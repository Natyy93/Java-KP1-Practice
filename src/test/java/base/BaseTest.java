
package base;

import com.microsoft.playwright.Page;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class BaseTest {

    protected Page page;

    @BeforeMethod
    public void setUp() {

        // Start browser
        PlaywrightManager.startBrowser();

        // Get page
        page = PlaywrightManager.getPage();
    }

    @AfterMethod
    public void tearDown() {

        // Close browser
        PlaywrightManager.closeBrowser();
    }
}

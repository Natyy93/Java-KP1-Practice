
package base;

import com.microsoft.playwright.*;

import config.ConfigManager;
import constants.FrameworkConstants;

public class PlaywrightManager {

    private static Playwright playwright;
    private static Browser browser;
    private static BrowserContext context;
    private static Page page;

    private PlaywrightManager() {
    }

    public static void startBrowser() {

        playwright = Playwright.create();

        BrowserType browserType;

        switch (ConfigManager.getBrowser().toLowerCase()) {

            case "firefox":
                browserType = playwright.firefox();
                break;

            case "webkit":
                browserType = playwright.webkit();
                break;

            case "chromium":
            default:
                browserType = playwright.chromium();
                break;
        }

        browser = browserType.launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(ConfigManager.isHeadless())
        );

        context = browser.newContext(
                new Browser.NewContextOptions()
                        .setViewportSize(
                                FrameworkConstants.VIEWPORT_WIDTH,
                                FrameworkConstants.VIEWPORT_HEIGHT
                        )
        );

        page = context.newPage();

        page.setDefaultTimeout(ConfigManager.getTimeout());
    }

    public static Page getPage() {
        return page;
    }

    public static void closeBrowser() {

        if (context != null) {
            context.close();
            context = null;
        }

        if (browser != null) {
            browser.close();
            browser = null;
        }

        if (playwright != null) {
            playwright.close();
            playwright = null;
        }

        page = null;
    }
}

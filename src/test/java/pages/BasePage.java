
package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.MouseButton;

public class BasePage {

    protected final Page page;

    public BasePage(Page page) {
        this.page = page;
    }

    // Navigate to URL
    public void navigate(String url) {
        page.navigate(url);
    }

    // Find element
    public Locator find(String selector) {
        return page.locator(selector);
    }

    // Click element
    public void click(String selector) {
        page.locator(selector).click();
    }

    // Double click
    public void doubleClick(String selector) {
        page.locator(selector).dblclick();
    }

    // Right click
    public void rightClick(String selector) {
        page.locator(selector).click(
                new Locator.ClickOptions()
                        .setButton(MouseButton.RIGHT)
        );
    }

    // Enter text
    public void fill(String selector, String text) {
        page.locator(selector).fill(text);
    }

    // Get element text
    public String getText(String selector) {
        return page.locator(selector).innerText();
    }

    // Get attribute
    public String getAttribute(String selector, String attribute) {
        return page.locator(selector).getAttribute(attribute);
    }

    // Count elements
    public int countElements(String selector) {
        return page.locator(selector).count();
    }
}

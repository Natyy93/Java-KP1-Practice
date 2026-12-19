
package pages;

import com.microsoft.playwright.Page;

public class SignUpPage extends BasePage {

    private static final String SIGN_UP_BUTTON =
            "div.flex.justify-center > a[href^='https://accounts.binance.com/'][href*='/register']";

    private static final String EMAIL_INPUT =
            "input[name='username']";
    private static final String PASSWORD_INPUT =
            "input[name='password']";


    public SignUpPage(Page page) {
        super(page);
    }

    // Get Sign Up button URL
    public String getSignUpButtonHref() {
        return getAttribute(SIGN_UP_BUTTON, "href");
    }

    // Click Sign Up button
    public void clickSignUp() {
        click(SIGN_UP_BUTTON);
    }

    // Enter email
    public void enterEmail(String email) {
        fill(EMAIL_INPUT, email);
    }


    private final String passwordInput = "input[name='password']";
    public void enterPassword(String password) {
        fill(passwordInput, password);
    }
}

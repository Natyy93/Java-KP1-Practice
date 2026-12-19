
/*package tests;

import base.BaseTest;
import com.microsoft.playwright.Locator;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ExampleTest extends BaseTest {

    // CONSTANTS

    private static final String BASE_URL =
      "https://www.binance.com";

     private static final String SIGN_UP_BUTTON =
     "div.flex.justify-center > a[href^='https://accounts.binance.com/'][href*='/register']";

    private static final String EMAIL_INPUT =
      "input[name='username']";

    private static final String EXPECTED_URL =
      "accounts.binance.com";


    @Test(dataProvider = "registrationData")
   public void binanceRegistrationTest(String userData) {

         1. Open Binance
       page.navigate(BASE_URL);

        2. Locate the Sign Up button
       Locator signUp = page.locator(SIGN_UP_BUTTON);

         3. Get href and verify URL
       String href = signUp.getAttribute("href");

       System.out.println("Sign Up href: " + href);

      Assert.assertTrue(
              href != null && href.contains(EXPECTED_URL),
               "Registration URL is incorrect: " + href
      );

         4. Click Sign Up
        signUp.click();

         5. Enter email/phone
        page.locator(EMAIL_INPUT).fill(userData);
    }


     DATA PROVIDER

    @DataProvider(name = "registrationData")
    public Object[][] registrationData() {

        return new Object[][] {
                {"test1@gmail.com"},
               {"test2@gmail.com"},
               {"test3@gmail.com"}
};
 }
} */

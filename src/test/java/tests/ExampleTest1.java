
package tests;

import base.BaseTest;
import config.ConfigManager;
import pages.SignUpPage;
import utils.JsonUtils;

import com.fasterxml.jackson.databind.JsonNode;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Step;

import org.testng.Assert;
import org.testng.annotations.Test;

@Feature("Sign Up")
public class ExampleTest1 extends BaseTest {

    @Test
    @Description("Verify that Sign Up button contains the expected registration URL and user can enter email")
    public void testSignUp() {

        JsonNode testData = JsonUtils.readJson(
                "testdata/signup-data.json"
        );

        JsonNode selectedUser = testData.get("users").get(0);
        String email = selectedUser.get("email").asText();

        page.navigate(ConfigManager.getBaseUrl());

        SignUpPage signUpPage = new SignUpPage(page);

        String href = signUpPage.getSignUpButtonHref();

        Assert.assertNotNull(
                href,
                "Sign Up button href should not be null"
        );

        Assert.assertTrue(
                href.contains(
                        ConfigManager.getExpectedRegistrationDomain()
                ),
                "Registration URL does not contain expected domain"
        );

        signUpPage.clickSignUp();

        signUpPage.enterEmail(email);
    }
}

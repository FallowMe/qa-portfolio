package lt.fallowme.tests.opencart;

import java.util.UUID;
import lt.fallowme.base.TestBase;
import lt.fallowme.pages.opencart.AccountSuccessPage;
import lt.fallowme.pages.opencart.HomePage;
import lt.fallowme.pages.opencart.MyAccountPage;
import lt.fallowme.pages.opencart.RegisterPage;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

abstract class OpenCartTestBase extends TestBase {

    protected static final String TEST_PASSWORD = "PortfolioTest42!";
    protected HomePage homePage;

    @BeforeEach
    void openHomePage() {
        driver.get(System.getProperty(
                "opencart.url",
                "https://opencart.abstracta.us/"
        ));

        homePage = new HomePage(driver);
    }

    protected String uniqueEmail() {
        return "qa.portfolio." + UUID.randomUUID() + "@example.com";
    }

    protected AccountSuccessPage registerAccount(String email) {
        homePage.clickMyAccount();
        homePage.clickRegister();

        RegisterPage registerPage = new RegisterPage(driver);

        registerPage.typeFirstName("Portfolio");
        registerPage.typeLastName("Test");
        registerPage.typeEmail(email);
        registerPage.typePhone("0000000000");
        registerPage.typePassword(TEST_PASSWORD);
        registerPage.typeConfirmPassword(TEST_PASSWORD);
        registerPage.agreeToPrivacyPolicy();
        registerPage.clickContinue();

        return new AccountSuccessPage(driver);
    }

    protected void assertAccountCreated(AccountSuccessPage page) {

        assertEquals(
                "Congratulations! Your new account has been successfully created!",
                page.getSuccessMessage(),
                "Registration confirmation message is incorrect"
        );

        assertEquals(
                "Your Account Has Been Created!",
                page.getPageTitle(),
                "Account success page title is incorrect"
        );

        assertTrue(
                page.getCurrentUrl().contains("route=account/success"),
                "Browser should navigate to the account success page"
        );
    }

    protected String createAccountAndLogout() {
        String email = uniqueEmail();

        assertAccountCreated(registerAccount(email));

        new MyAccountPage(driver).logout();

        return email;
    }
}

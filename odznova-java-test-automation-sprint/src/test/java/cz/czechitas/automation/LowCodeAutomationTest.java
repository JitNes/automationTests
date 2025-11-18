package cz.czechitas.automation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Test class for custom student tests
 *
 * @author Jiri Koudelka
 * @since 1.0.0
 */
final class LowCodeAutomationTest extends TestRunner {


    public static final String EMAIL = "auto@email.cz";
    public static final String PASS = "Auto25";


    @Test
    void newAccountCreation() {

        var randomName = browser.generateRandomName(4);
        var randomSurname = browser.generateRandomSurname(6);
        var randomEmail = browser.generateRandomEmail(5);
        var randomPass = browser.generateRandomPassword(8);

        browser.loginSection.clickLoginMenuLink();
        browser.loginSection.clickRegisterButton();
        browser.registerSection.insertFirstAndLastName(randomName, randomSurname);
        browser.registerSection.insertEmail(randomEmail);
        browser.registerSection.insertPassword(randomPass);
        browser.registerSection.insertPasswordConfirmation(randomPass);
        browser.registerSection.clickRegisterButton();
        asserter.applicationSection.checkIsLoggedIn();


    }

    @Test
    void notLogInWithoutRegistration() {

        var randomEmail = browser.generateRandomEmail(5);
        var randomPass = browser.generateRandomPassword(8);

        browser.loginSection.clickLoginMenuLink();
        browser.loginSection.insertEmail(randomEmail);
        browser.loginSection.insertPassword(randomPass);
        browser.loginSection.clickLoginMenuLink();
        asserter.loginSection.checkUserIsNotLoggedIn();
    }

    void LogIn(String email, String password) {
        browser.loginSection.clickLoginMenuLink();
        browser.loginSection.insertEmail(email);
        browser.loginSection.insertPassword(password);
        browser.loginSection.clickLoginButton();
    }

    @Test
    void logInOnPagePrihlasky() {
        LogIn(EMAIL, PASS);
        asserter.generalSection.checkCurrentUrl("https://team8-2022brno.herokuapp.com/zaci");
    }

    @Test

    void logOut() {
        LogIn("auto@email.cz", "Auto25");
        asserter.loginSection.checkUserIsLoggedIn("Automation");
        browser.loginSection.logout();
        asserter.loginSection.checkUserIsNotLoggedIn();
    }

    @Test
    void applicationCreate() {
        LogIn(EMAIL, PASS);
        browser.applicationSection.clickCreateNewApplicationButton();
        browser.applicationSection.selectProgrammingSection();
        browser.applicationSection.clickCreatePythonApplicationButton();
        browser.applicationDetailsSection.selectTerm("02.02. - 06.02.2026");
        var randomStudentName = browser.generateRandomName(5);
        browser.applicationDetailsSection.insertStudentFirstName(randomStudentName);
        var randomStudentSurname = browser.generateRandomSurname(8);
        browser.applicationDetailsSection.insertStudentLastName(randomStudentSurname);
        browser.applicationDetailsSection.insertBirthdate("2.4.2019");
        browser.applicationDetailsSection.selectCashPaymentMethod();
        browser.applicationDetailsSection.clickAcceptTermsCheckbox();
        browser.applicationDetailsSection.clickCreateApplicationButton();

        browser.headerMenu.goToApplicationsSection();
        browser.applicationSection.search(randomStudentSurname);
        browser.applicationSection.openFirstApplicationDetailsPage();
        asserter.applicationDetailSection.checkLastName(randomStudentSurname);
    }

    @Test
    void resetPassword() {

        var randomName = browser.generateRandomName(4);
        var randomSurname = browser.generateRandomSurname(6);
        var randomEmail = browser.generateRandomEmail(5);
        //var randomPass = browser.generateRandomPassword(8);
        //var randomPass2 = browser.generateRandomPassword(6);

        browser.loginSection.clickLoginMenuLink();
        browser.loginSection.clickRegisterButton();
        browser.registerSection.insertFirstAndLastName(randomName, randomSurname);
        browser.registerSection.insertEmail(randomEmail);
        browser.registerSection.insertPassword(randomName + 2 + "B");
        browser.registerSection.insertPasswordConfirmation(randomName + 2 + "B");
        //browser.waitFor(3);
        browser.registerSection.clickRegisterButton();

        browser.profileSection.goToProfilePage();
        browser.loginSection.logout();

        LogIn(randomEmail, randomName + 2 + "B");

        browser.profileSection.goToProfilePage();

        browser.profileSection.insertPassword(randomSurname + 2 + "B");
        browser.profileSection.insertPasswordVerification(randomSurname + 2 + "B");
        browser.profileSection.clickChangeButton();
        browser.waitFor(10);

        browser.profileSection.goToProfilePage();
        browser.loginSection.logout();

        LogIn(randomEmail, randomSurname + 2 + "B");
        asserter.loginSection.checkUserIsLoggedIn(randomName);
    }

    @Test
    void notRegisterUserDoNotGetPassword() {

        browser.loginSection.clickLoginMenuLink();
        browser.profileSection.clickForgotPass();
        var randomName = browser.generateRandomName(6);
        browser.profileSection.insertEmail(randomName + "@" + "seznam.cz");
        browser.profileSection.clickResetPassButton();
        asserter.loginSection.checkNotPossibleFindEmail();
    }

}

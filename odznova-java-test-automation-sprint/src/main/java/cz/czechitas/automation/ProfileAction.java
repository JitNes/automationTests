package cz.czechitas.automation;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.Objects;

/**
 * Profile specific selenium actions
 *
 * @author Jiri Koudelka
 * @since 1.0.0
 */
@ParametersAreNonnullByDefault
final class ProfileAction {

    private final ElementFinder elementFinder;

    ProfileAction(ElementFinder elementFinder) {
        this.elementFinder = Objects.requireNonNull(elementFinder);
    }

    void goToProfilePage() {
        var loggedInUserElement = elementFinder.findByXPath("//*[@id='navbarSupportedContent']//a[@class='dropdown-toggle']");
        loggedInUserElement.click();
        var profileButton = elementFinder.findByXPath("//*[@id='navbarSupportedContent']//a[contains(text(), 'Profil')]");
        profileButton.click();
    }

    void insertPassword(String password) {
        var passwordInput = elementFinder.findByXPath("//*[@id='password']");
        passwordInput.clear();
        passwordInput.sendKeys(password);
    }

    void insertPasswordVerification(String password) {
        var passwordControlInput = elementFinder.findByXPath("//*[@id='password-confirm']");
        passwordControlInput.sendKeys(password);
    }

    void clickChangeButton() {
        var changeButton = elementFinder.findByXPath("//button[@type='submit']");
        changeButton.click();
    }

    void clickForgotPass() {
        var clickForgotPasswordButton = elementFinder.findByXPath("/html/body/div/div/div/div/div/div/form/div[3]/div/a");
        clickForgotPasswordButton.click();
    }

    void insertEmail(String email) {
        Objects.requireNonNull(email);
        var emailInput = elementFinder.findByXPath("/html/body/div/div/div/div/div/div[1]/form/div[1]/div/input");
        emailInput.clear();
        emailInput.sendKeys(email);
    }

    void clickResetPassButton() {
        var resetButton = elementFinder.findByXPath("/html/body/div/div/div/div/div/div[1]/form/div[2]/div/button");
        resetButton.click();
    }

}

package cz.czechitas.automation;

import org.openqa.selenium.WebDriver;

import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import java.util.Objects;
import java.util.Random;

/**
 * Selenium actions facade for working with browser
 *
 * @author Jiri Koudelka
 * @since 1.0.0
 */
@SuppressWarnings("unused")
@ParametersAreNonnullByDefault
final class SeleniumActionFacade {

    private final Random random = new Random();

    final PublicMenuAction headerMenu;
    final InternalMenuAction internalMenu;
    final LoginAction loginSection;
    final OrderAction orderSection;
    final OrderDetailAction orderDetailSection;
    final ApplicationAction applicationSection;
    final ApplicationDetail applicationDetailsSection;
    final ProfileAction profileSection;
    final RegisterAction registerSection;

    public SeleniumActionFacade(WebDriver driver) {
        var elementFinder = new ElementFinder(Objects.requireNonNull(driver));
        this.headerMenu = new PublicMenuAction(elementFinder);
        this.internalMenu = new InternalMenuAction(elementFinder);
        this.loginSection = new LoginAction(elementFinder);
        this.orderSection = new OrderAction(elementFinder);
        this.orderDetailSection = new OrderDetailAction(elementFinder);
        this.applicationSection = new ApplicationAction(elementFinder);
        this.applicationDetailsSection = new ApplicationDetail(elementFinder);
        this.profileSection = new ProfileAction(elementFinder);
        this.registerSection = new RegisterAction(elementFinder);
    }

    void waitFor(long seconds) {
        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException interruptedException) {
            Thread.currentThread().interrupt();
        }
    }

    @Nonnull
    String generateRandomName(int nameLength) {
        var leftLimit = 97;
        var rightLimit = 122;

        return random.ints(leftLimit, rightLimit + 1)
                .limit(nameLength)
                .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append)
                .toString();
    }

    String generateRandomSurname(int nameLength) {
        var leftLimit = 97;
        var rightLimit = 122;

        return random.ints(leftLimit, rightLimit + 1)
                .limit(nameLength)
                .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append)
                .toString();
    }

    String generateRandomEmail(int nameLength) {
        var randomName = generateRandomName(nameLength);
        var domain = "email" + ".com";

        return randomName + "@" + domain;
    }

    String generateRandomPassword(int length) {
        String characters = "abcdefghijklmnopkrstqwuvxyz"
                + "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
                + "1234567890"
                + "!@#$%";
        var random = new java.util.Random();
        var password = new StringBuilder();

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(characters.length());
            password.append(characters.charAt(index));
        }

        return password.toString();
    }
}

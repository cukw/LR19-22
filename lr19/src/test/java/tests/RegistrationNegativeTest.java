package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Link;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import pages.LoginPage;
import pages.RegistrationPage;

@Epic("Регистрация пользователя")
@Feature("Негативные сценарии регистрации")
@Owner("Студент")
@Link(name = "FinalSurge", url = "https://log.finalsurge.com")
public class RegistrationNegativeTest extends BaseTest {

    @Test(description = "Пустая форма - required поля")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Валидация обязательных полей")
    public void emptyFormShouldShowRequiredErrors() {
        RegistrationPage page = new LoginPage()
                .openMainPage()
                .goToRegistration()
                .shouldBeOpened();
        page.submit()
            .shouldHaveValidationErrors();
    }

    @Test(description = "Невалидный email")
    @Severity(SeverityLevel.NORMAL)
    @Story("Валидация email")
    public void invalidEmailShouldShowFormatError() {
        RegistrationPage page = new LoginPage()
                .openMainPage()
                .goToRegistration()
                .shouldBeOpened();
        page.fillForm("John", "Doe", "invalid", "Passw0rd!", "Passw0rd!")
                .submit()
                .fieldShouldHaveError("create_email");
    }

    @Test(description = "Короткий пароль")
    @Severity(SeverityLevel.NORMAL)
    @Story("Валидация пароля")
    public void shortPasswordShouldShowPolicyError() {
        RegistrationPage page = new LoginPage()
                .openMainPage()
                .goToRegistration()
                .shouldBeOpened();
        page.fillForm("John", "Doe", "test@test.com", "123", "123")
                .submit()
                .fieldShouldHaveError("password_meter");
    }

    @Test(description = "Несовпадающие пароли")
    @Severity(SeverityLevel.NORMAL)
    @Story("Подтверждение пароля")
    public void mismatchedPasswordsShouldShowError() {
        RegistrationPage page = new LoginPage()
                .openMainPage()
                .goToRegistration()
                .shouldBeOpened();
        page.fillForm("John", "Doe", "test@test.com", "Passw0rd!", "Mismatch!")
                .submit()
                .shouldBeOpened();  // Форма осталась = ошибка
    }

    @Test(description = "Email с пробелами")
    @Severity(SeverityLevel.TRIVIAL)
    @Story("Валидация email")
    public void emailWithSpacesShouldShowError() {
        RegistrationPage page = new LoginPage()
                .openMainPage()
                .goToRegistration()
                .shouldBeOpened();
        page.fillForm("Иван", "Петров", "test @example.com", "Password123!", "Password123!")
                .submit()
                .fieldShouldHaveError("create_email");
    }

    @Test(description = "Пустые имена")
    @Severity(SeverityLevel.NORMAL)
    @Story("Валидация имени")
    public void emptyNameFieldsShouldShowErrors() {
        RegistrationPage page = new LoginPage()
                .openMainPage()
                .goToRegistration()
                .shouldBeOpened();
        page.fillForm("", "", "test@example.com", "Password123!", "Password123!")
                .submit()
                .fieldShouldHaveError("create_first")
                .fieldShouldHaveError("create_last");
    }

    @Test(description = "Длинное имя")
    @Severity(SeverityLevel.MINOR)
    @Story("Валидация длины")
    public void veryLongNameShouldShowValidation() {
        String longName = "A".repeat(100);
        RegistrationPage page = new LoginPage()
                .openMainPage()
                .goToRegistration()
                .shouldBeOpened();
        page.fillForm(longName, "Short", "test@example.com", "Password123!", "Password123!")
                .submit()
                .shouldBeOpened();  // Сервер отклонит
    }
}

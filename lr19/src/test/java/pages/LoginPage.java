package pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class LoginPage {

    private final SelenideElement loginEmail = $("#login_name");
    private final SelenideElement loginPassword = $("#login_password");
    private final SelenideElement loginButton = $("#login_button");
    private final SelenideElement registerLink = $("a[href*='register.cshtml']");

    @Step("Открыть главную страницу FinalSurge")
    public LoginPage openMainPage() {
        open("/");
        return this;
    }

    @Step("Перейти к форме регистрации")
    public RegistrationPage goToRegistration() {
        registerLink.shouldBe(visible).click();
        return new RegistrationPage();
    }

    @Step("Выполнить логин с email: {email} и паролем: {password}")
    public void login(String email, String password) {
        loginEmail.setValue(email);
        loginPassword.setValue(password);
        loginButton.click();
    }

    @Step("Проверить, что страница логина открыта")
    public LoginPage shouldBeOpened() {
        loginButton.shouldBe(visible);
        return this;
    }
}
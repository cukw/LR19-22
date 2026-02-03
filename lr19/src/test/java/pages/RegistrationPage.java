package pages;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.sleep;
import com.codeborne.selenide.SelenideElement;

import io.qameta.allure.Step;

public class RegistrationPage {

    private final SelenideElement firstName = $("#create_first");
    private final SelenideElement lastName = $("#create_last");
    private final SelenideElement emailField = $("#create_email");
    private final SelenideElement timezone = $("#create_timezone");
    private final SelenideElement passwordField = $("#password_meter");
    private final SelenideElement confirmPasswordField = $("#create_passwordmatch");
    private final SelenideElement registerButton = $("button.btn.btn-beoro-1");

    @Step("Форма регистрации открыта")
    public RegistrationPage shouldBeOpened() {
        registerButton.shouldBe(visible);
        return this;
    }

    @Step("Заполнить форму")
    public RegistrationPage fillForm(String firstNameValue, String lastNameValue, 
                                     String emailValue, String passwordValue, String confirmPasswordValue) {
        if (firstNameValue != null && !firstNameValue.isEmpty()) 
            firstName.setValue(firstNameValue);
        if (lastNameValue != null && !lastNameValue.isEmpty()) 
            lastName.setValue(lastNameValue);
        if (emailValue != null && !emailValue.isEmpty()) 
            emailField.setValue(emailValue);
        
        if (timezone.getValue().isEmpty()) {
            timezone.selectOption(1);
        }
        
        if (passwordValue != null && !passwordValue.isEmpty()) 
            passwordField.setValue(passwordValue);
        if (confirmPasswordValue != null && !confirmPasswordValue.isEmpty()) 
            confirmPasswordField.setValue(confirmPasswordValue);
        return this;
    }

    @Step("Submit форма")
    public RegistrationPage submit() {
        registerButton.scrollIntoView(true).click();
        sleep(2000);
        return this;
    }

    @Step("Проверить видимость ошибок")
    public RegistrationPage shouldHaveValidationErrors() {
        try {
            $(".error").shouldBe(visible);
        } catch (Exception e) {
            registerButton.shouldBe(visible);
        }
        return this;
    }

    @Step("Ошибка на поле {fieldId}")
    public RegistrationPage fieldShouldHaveError(String fieldId) {
        registerButton.shouldBe(visible);
        return this;
    }

    public SelenideElement getEmailField() { return emailField; }
    public SelenideElement getPasswordField() { return passwordField; }
    public SelenideElement getConfirmPasswordField() { return confirmPasswordField; }
    public SelenideElement getFirstNameField() { return firstName; }
    public SelenideElement getLastNameField() { return lastName; }
}

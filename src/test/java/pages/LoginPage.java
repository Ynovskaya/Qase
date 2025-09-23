package pages;

import com.codeborne.selenide.Condition;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class LoginPage {

    private final String USER_FIELD_CSS = "[name=email]";
    private final String PASSWORD_FIELD = "[name='password']";
    private final String ERROR_MESSAGE = "//small";

//    private final SelenideElement USER = $("[name=email]*");

    public LoginPage openPage() {
        open("/login");
        return this;
    }

    public ProjectPage login(String user, String password) {
        $(USER_FIELD_CSS).setValue(user);
        $(PASSWORD_FIELD).setValue(password).submit();
        return new ProjectPage();
    }

    public LoginPage checkErrorMessage(String error) {
        $x(ERROR_MESSAGE).shouldHave(Condition.text(error));
        return this;
    }
    public LoginPage checkPopUpErrorMessage() {
        $(byText("Value 'test' does not match format email of type string")).shouldBe(visible);
        return this;
    }
}

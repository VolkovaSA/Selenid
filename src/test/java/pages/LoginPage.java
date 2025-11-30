package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;

public class LoginPage {
    private final SelenideElement emailInput = $("[name=email]");
    private final SelenideElement passwordInput = $("[name=password]");
    private final SelenideElement loginBtn = $x("//*[text()='Sign in']");
    private final ElementsCollection titles = $$x("//*[text()='Sign in']");

    public LoginPage openPage() {
        open("/login");
        return this;
    }

    public LoginPage loginUser(String user, String pass) {
        emailInput.setValue(user);
        passwordInput.sendKeys(pass);
        loginBtn.click();
        return this;
    }
}

package pages;

import com.codeborne.selenide.ElementsCollection;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;

public class ProductsPage {
    private static final String TEXT_PATTERN = "//*[text()='%s']";
    //private static final String CSS_DATA_PATTERN = "[data-test='%s']";
    private ElementsCollection projects = $$x("//tr//a");

    public ProductsPage waitTillPageOpen() {
        $x(TEXT_PATTERN.formatted("Projects")).should(exist).shouldBe(visible);
        return this;
    }

    public ProductsPage projectExists() {
        projects.findBy(text("Demo Project")).shouldBe(visible, Duration.ofSeconds(15));
        return this;
    }
}

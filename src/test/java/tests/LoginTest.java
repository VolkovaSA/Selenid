package tests;

import com.codeborne.selenide.Selenide;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;


public class LoginTest extends BaseTest {

    @Test
    public void openProject() {
        LoginPage loginPage = new LoginPage();
        ProductsPage productsPage = new ProductsPage();
        loginPage
                .openPage()
                .loginUser("sveta.test6@gmail.com", "1234ASDF!@#$qwe");
        Selenide.sleep(15000);
        productsPage
                .waitTillPageOpen()
                .projectExists();
    }
}
